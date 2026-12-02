package utils;

import cluster.IPart;
import cluster.ResourceManager;
import java.util.*;

/**
 * Distributed input queue that interacts with a ResourceManager to provide
 * parts assigned to a specific node.
 */
public class DistributedInputQueue<T> implements IInputQueue<T> {
    private final ResourceManager<T, ?, ?> resourceManager;
    private final String nodeId;
    private final List<IPart<T>> availableParts = new ArrayList<>();

    public DistributedInputQueue(ResourceManager<T, ?, ?> resourceManager, String nodeId) {
        this.resourceManager = resourceManager;
        this.nodeId = nodeId;
    }

    @Override
    public String getNextPath() {
        if (availableParts.isEmpty()) {
            return null;
        }
        // In a real distributed environment, this would poll a communication channel.
        // Here, we retrieve the parts from the resource manager that are assigned to this node.
        List<IPart<T>> assigned = resourceManager.getPartsForNode(nodeId);
        if (assigned != null && !assigned.isEmpty()) {
            // For simplicity in this skeleton, we take the first one
            IPart<T> part = assigned.get(0);
            availableParts.add(part);
            return part.toString();
        }
        return null;
    }

    @Override
    public void putInput(List<IPart<T>> in) {
        availableParts.addAll(in);
    }

    @Override
    public boolean hasNextInput() {
        return !availableParts.isEmpty();
    }

    public List<IPart<T>> getAvailableParts() {
        return availableParts;
    }
}