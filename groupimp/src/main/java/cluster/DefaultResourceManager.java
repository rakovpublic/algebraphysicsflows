package cluster;

import filesystems.IPath;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Default implementation of the ResourceManager for managing cluster nodes and tasks.
 */
public class DefaultResourceManager<T, O, P extends IPath> implements ResourceManager<T, O, P> {

    private final Map<String, String> activeNodes = new ConcurrentHashMap<>();
    private final Map<String, String> nodeStatus = new ConcurrentHashMap<>();
    private final Map<IPart<T>, String> assignments = new ConcurrentHashMap<>();

    @Override
    public boolean registerNode(String nodeId, String node_ip) {
        activeNodes.put(nodeId, node_ip);
        nodeStatus.put(nodeId, "READY");
        return true;
    }

    @Override
    public boolean unregisterNode(String nodeId) {
        activeNodes.remove(nodeId);
        nodeStatus.remove(nodeId);
        return true;
    }

    @Override
    public boolean assignTask(IPart<T> part, String nodeId) {
        if (activeNodes.containsKey(nodeId)) {
            assignments.put(part, nodeId);
            return true;
        }
        return false;
    }

    @Override
    public List<String> getActiveNodes() {
        return new ArrayList<>(activeNodes.keySet());
    }

    @Override
    public String getNodeStatus(String nodeId) {
        return nodeStatus.getOrDefault(nodeId, "UNKNOWN");
    }

    @Override
    public List<IPart<T>> getPartsForNode(String nodeId) {
        List<IPart<T>> parts = new ArrayList<>();
        for (Map.Entry<IPart<T>, String> entry : assignments.entrySet()) {
            if (entry.getValue().equals(nodeId)) {
                parts.add(entry.getKey());
            }
        }
        return parts;
    }
}