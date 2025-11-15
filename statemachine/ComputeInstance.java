public class ComputeInstance {
    private ComputeInstanceContext _fsm;

    private int cpu;

    private int memory;

    private string osType;

    public ComputeInstance() {
        _fsm = new ComputeInstanceContext(this);
    }

    public ComputeInstanceContext getContext() {
        return _fsm;
    }

    public void resize() {
        throw new RuntimeException("Not Implemented!");
    }

    public void reboot() {
        throw new RuntimeException("Not Implemented!");
    }

    public void provision()() {
        _fsm.provision()();
        throw new RuntimeException("Not Implemented!");
    }

    public void stop()() {
        _fsm.stop()();
        throw new RuntimeException("Not Implemented!");
    }

    public void start()() {
        _fsm.start()();
        throw new RuntimeException("Not Implemented!");
    }

    public void terminate()() {
        _fsm.terminate()();
        throw new RuntimeException("Not Implemented!");
    }

    public void forceTerminate()() {
        _fsm.forceTerminate()();
        throw new RuntimeException("Not Implemented!");
    }

}