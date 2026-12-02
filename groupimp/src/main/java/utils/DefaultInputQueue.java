package utils;

import cluster.IPart;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedList;

/**
 * Default implementation of the input queue for local execution.
 */
public class DefaultInputQueue<T> implements IInputQueue<T> {
    private final LinkedList<IPart<T>> queue = new LinkedList<>();

    @Override
    public String getNextPath() {
        if (queue.isEmpty()) {
            return null;
        }
        IPart<T> part = queue.poll();
        // This assumes IPart has a toString() that returns the path
        return part.toString();
    }

    @Override
    public void putInput(List<IPart<T>> in) {
        queue.addAll(in);
    }

    @Override
    public boolean hasNextInput() {
        return !queue.isEmpty();
    }
}