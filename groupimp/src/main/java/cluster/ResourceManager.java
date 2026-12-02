package cluster;

import filesystems.IPath;
import java.util.List;

/**
 * Manages the cluster resources, including node health,
 * task distribution, and resource allocation.
 * 
 * @param <T> The type of data being processed.
 * @param <O> The type of output.
 * @param <P> The path type.
 */
public interface ResourceManager<T, O, P extends IPath> {
    /**
     * Registers a new node in the cluster.
     * @param nodeId Unique identifier for the node.
     * @param node_ip IP or address of the node.
     * @return Success status.
     */
    boolean registerNode(String nodeId, String node_ip);

    /**
     * Removes a node from the cluster.
     * @param nodeId Unique identifier for the node.
     * @return Success status.
     */
    boolean unregisterNode(String nodeId);

    /**
     * Assigns a part of the input to a specific node.
     * @param part The data part.
     * @param nodeId The target node.
     * @return Success status.
     */
    boolean assignTask(IPart<T> part, String nodeId);

    /**
     * Retrieves the list of active nodes.
     * @return List of node IDs.
     */
    List<String> getActiveNodes();

    /**
     * Gets the status of a specific node.
     * @param nodeId Unique identifier.
     * @return Status string.
     */
    String getNodeStatus(String nodeId);

    /**
     * Retrieves the parts assigned to a specific node.
     * @param nodeId Unique identifier.
     * @return List of assigned parts.
     */
    List<IPart<T>> getPartsForNode(String nodeId);
}