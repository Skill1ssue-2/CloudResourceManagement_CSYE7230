public class ComputeInstance extends Resource {
private ComputeInstanceContext _fsm;


	private int cpu;
	private int memory;
	private string osType;

	public void resize() {
		// TODO - implement ComputeInstance.resize
		throw new UnsupportedOperationException();
	}

	public void reboot() {
		// TODO - implement ComputeInstance.reboot
		throw new UnsupportedOperationException();
	}

    public ComputeInstance() {
        _fsm = new ComputeInstanceContext(this);
    }

    public ComputeInstanceContext getContext() {
        return _fsm;
    }

    public void provision() {
        _fsm.provision();
        throw new RuntimeException("Not Implemented!");
    }

    public void stop(){
        _fsm.stop()();
        throw new RuntimeException("Not Implemented!");
    }

    public void start() {
        _fsm.start();
        throw new RuntimeException("Not Implemented!");
    }

    public void terminate() {
        _fsm.terminate();
        throw new RuntimeException("Not Implemented!");
    }

    public void forceTerminate(){
        _fsm.forceTerminate();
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