package statemachine;

public class ComputeInstance implements IComputeInstanceOwner {
    private ComputeInstanceContext _fsm;

    private int cpu;

    private int memory;

    private String osType;

    public ComputeInstance() {
        _fsm = new ComputeInstanceContext(this);
    }

    public ComputeInstanceContext getContext() {
        return _fsm;
    }

    // Guard conditions for state machine
    public boolean resourcesAvailable() {
        return cpu > 0 && memory > 0;
    }

    public boolean networkAttached() {
        return true; // Simplified for demo
    }

    public boolean noActiveVolumes() {
        return true; // Simplified for demo
    }

    public void resize() {
        throw new RuntimeException("Not Implemented!");
    }

    public void reboot() {
        throw new RuntimeException("Not Implemented!");
    }

    public void provision() {
        _fsm.provision();
    }

    public void stop() {
        _fsm.stop();
    }

    public void start() {
        _fsm.start();
    }

    public void terminate() {
        _fsm.terminate();
    }

    public void forceTerminate() {
        _fsm.forceTerminate();
    }

}
