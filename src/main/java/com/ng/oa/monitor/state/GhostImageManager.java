package com.ng.oa.monitor.state;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;

import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;

import uci.types.GhostEtherealPlaneType;
import uci.types.SystemID_Type;

/**
 * Class manages the states of the ghosts
 */
public class GhostImageManager {

	private static final int GHOST_TOTAL = 10;
	private static final int GHOST_GRID_X_MAX = 10;
	private static final int GHOST_GRID_Y_MAX = 4;
	private static final GhostImageManager ghostImageManager = new GhostImageManager();
	private static final String GHOST_IMG_PATTERN = "classpath*:static/ghost-images/*.svg";
	private final ArrayList<String> availableGhosts = new ArrayList<>();;
	private final ArrayList<String> allGhosts = new ArrayList<>();
	private final HashMap<UUID, String> systemUuidGhostHashmap = new HashMap<>();
	private final ArrayList<GhostInfoContainer> ghostContainersArray = new ArrayList<>();
	
	private GhostImageManager() {}
	
	public static GhostImageManager getInstance() {
		
		return ghostImageManager;
	}
	
	/**
	 * Entry point for starting the manager 
	 * 
	 * @param namesOfGhostImages
	 */
	public void initialize(ArrayList<String> namesOfGhostImages) {
		
		if (namesOfGhostImages.isEmpty()) {
			getGhostNamesFromResourceFolder(namesOfGhostImages);
		}
		
		for (String ghostName : namesOfGhostImages) {
			availableGhosts.add(ghostName);
			allGhosts.add(ghostName);
			ghostContainersArray.add(new GhostInfoContainer(ghostName));
		}
		updateGhostLocation();
	}
	
	/**
	 * Scans for ghost images in the resource folder
	 */
	private void getGhostNamesFromResourceFolder(ArrayList<String> namesOfGhostImages) {
		
		ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();

		try {
			Resource[] resources = resolver.getResources(GHOST_IMG_PATTERN);

			for (Resource resource : resources) {
				String fileName = resource.getFilename();
				if (fileName != null) {
					namesOfGhostImages.add(fileName);
				}
			}
		} catch (IOException e) {
			throw new IllegalStateException("Unable to read ghost image resources", e);
		}

	}
	
	public synchronized String getRandomGhostFileName(UUID systemUuid) {
		
		Random random = new Random();
		// This is used for initial ghost assignment to systems
		if (availableGhosts.isEmpty()) {
			recycleGhosts();
		}
		
		// If they have already requested a ghost, give them
		// the same one back until they complete the challenge
		if (systemUuidGhostHashmap.containsKey(systemUuid)) {
			return systemUuidGhostHashmap.get(systemUuid);
		}
		
		String ghostName = availableGhosts.get(random.nextInt(availableGhosts.size()));
		availableGhosts.remove(ghostName);
		systemUuidGhostHashmap.put(systemUuid, ghostName);
		return ghostName;
	}
	
	/**
	 * This is used to update the location of the ghost.
	 */
	public synchronized void updateGhostLocation() {
		
		ArrayList<Pair> uniqueCords = new ArrayList<>();
		Random random = new Random();
		for (int i=0; i < GHOST_TOTAL; i++) {
			Pair xAndYCoords = generateUniqueCoords(uniqueCords, random);
			ghostContainersArray.get(i).updateCordinates(xAndYCoords.getX(), xAndYCoords.getY());
		}
	}

	public synchronized void validateGhostLocation(SystemID_Type sysId, GhostEtherealPlaneType coords) {
		if (systemUuidGhostHashmap.containsKey(sysId.getUUID())){
			String ghostName = systemUuidGhostHashmap.get(sysId.getUUID());
			systemUuidGhostHashmap.remove(sysId.getUUID());
			for (GhostInfoContainer ghostCont: ghostContainersArray) {
				if (ghostCont.getGhostImageFilePath().equals(ghostName)) {
					if (validateCoords(coords, ghostCont) && !ghostCont.getCapturedBySystem().contains(sysId.getDescriptiveLabel())) {
						// The logic to display this is on the front end
						ghostCont.addCapturedBySystem(sysId.getDescriptiveLabel());
					}
					break;
				}
			}
		}
		
		// This will check if all ghost have been captured
		if (allGhostHaveBeenCaptured()) {
			removeCapturedBySystemFromGhostInfoContainers();
		}
		return;
	}
	
	public synchronized ArrayList<GhostInfoContainer> getGhostContainerList() {
		return ghostContainersArray;
	}
	
	private Pair generateUniqueCoords(ArrayList<Pair> uniqueCords, Random random) {
		
		boolean pairIsUnique = false;
		Pair pair = new Pair(random.nextInt(GHOST_GRID_X_MAX), random.nextInt(GHOST_GRID_Y_MAX));
		while (!pairIsUnique) {
			if (uniqueCords.isEmpty()) {
				pairIsUnique = true;
			}
			for(int i = 0; i < uniqueCords.size(); i++) {
				Pair otherPairs = uniqueCords.get(i);
				if (otherPairs.getX() == pair.getX() && otherPairs.getY() == pair.getY()) {
					pairIsUnique = false;
					pair = new Pair(random.nextInt(GHOST_GRID_X_MAX), random.nextInt(GHOST_GRID_Y_MAX));
					break;
				}
				else {
					pairIsUnique = true;
				}
			} 
		}
		uniqueCords.add(pair);
		return pair;
	}
	
	private boolean validateCoords(GhostEtherealPlaneType coords, GhostInfoContainer ghostCont) {
		boolean retval = false;
		if (coords.getX_GridLocation() == ghostCont.getxCord() && coords.getY_GridLocation() == ghostCont.getyCord()) {
			retval = true;
		}
		return retval;
	}
	
	private synchronized void recycleGhosts() {
		allGhosts.forEach(ghostName -> availableGhosts.add(ghostName));
	}
	
	private synchronized void removeCapturedBySystemFromGhostInfoContainers() {
		ghostContainersArray.forEach(ghostCont -> ghostCont.clearCapturedBySystem());
	}
	
	private synchronized boolean allGhostHaveBeenCaptured() {
		boolean retval = true;
		for (GhostInfoContainer ghostCont: ghostContainersArray) {
			if (ghostCont.getCapturedBySystem().isEmpty()) {
				retval = false;
			}
		}
		return retval;
	}
	
	/**
	 * Simple pair class
	 */
	private class Pair {
		
		private final int x;
		private final int y;
		
		public Pair(int x, int y) {
			this.x = x;
			this.y = y;
		}
		
		public int getX() {
			return x;
		}
		
		public int getY() {
			return y;
		}
		
		@Override
		public boolean equals(Object obj) {
			if (this == obj) return true;
			if (obj == null || getClass() != obj.getClass()) return false;
			
			Pair pair = (Pair) obj;
			return x == pair.x && y == pair.y;
		}
		
		@Override
		public int hashCode() {
			return 31 * x + y;
		}
	}
}
