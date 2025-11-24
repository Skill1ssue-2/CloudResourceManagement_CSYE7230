package statemachine;

/**
 * Interface for objects that own a ComputeInstanceContext.
 * Provides guard conditions needed by the state machine.
 */
public interface IComputeInstanceOwner {
    /**
     * Guard condition: Check if resources are available.
     * @return true if CPU and memory are allocated
     */
    boolean resourcesAvailable();

    /**
     * Guard condition: Check if network is attached.
     * @return true if network is attached
     */
    boolean networkAttached();

    /**
     * Guard condition: Check if there are no active volumes.
     * @return true if no volumes are attached
     */
    boolean noActiveVolumes();
}
