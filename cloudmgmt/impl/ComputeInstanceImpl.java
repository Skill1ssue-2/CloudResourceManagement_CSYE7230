/**
 */
package cloudmgmt.impl;

import cloudmgmt.CloudResourceManagementPackage;
import cloudmgmt.ComputeInstance;
import cloudmgmt.ResourceState;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import statemachine.ComputeInstanceContext;
import statemachine.IComputeInstanceOwner;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Compute Instance</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.impl.ComputeInstanceImpl#getCpu <em>Cpu</em>}</li>
 *   <li>{@link cloudmgmt.impl.ComputeInstanceImpl#getMemory <em>Memory</em>}</li>
 *   <li>{@link cloudmgmt.impl.ComputeInstanceImpl#getOsType <em>Os Type</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ComputeInstanceImpl extends ResourceImpl implements ComputeInstance, IComputeInstanceOwner {
	/**
	 * The default value of the '{@link #getCpu() <em>Cpu</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCpu()
	 * @generated
	 * @ordered
	 */
	protected static final int CPU_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getCpu() <em>Cpu</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCpu()
	 * @generated
	 * @ordered
	 */
	protected int cpu = CPU_EDEFAULT;

	/**
	 * The default value of the '{@link #getMemory() <em>Memory</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMemory()
	 * @generated
	 * @ordered
	 */
	protected static final int MEMORY_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getMemory() <em>Memory</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMemory()
	 * @generated
	 * @ordered
	 */
	protected int memory = MEMORY_EDEFAULT;

	/**
	 * The default value of the '{@link #getOsType() <em>Os Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOsType()
	 * @generated
	 * @ordered
	 */
	protected static final String OS_TYPE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getOsType() <em>Os Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOsType()
	 * @generated
	 * @ordered
	 */
	protected String osType = OS_TYPE_EDEFAULT;

	/**
	 * State Machine Context for managing instance lifecycle.
	 * @generated NOT
	 */
	private ComputeInstanceContext _fsm;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ComputeInstanceImpl() {
		super();
		// Initialize state machine context
		_fsm = new ComputeInstanceContext(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CloudResourceManagementPackage.Literals.COMPUTE_INSTANCE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getCpu() {
		return cpu;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCpu(int newCpu) {
		int oldCpu = cpu;
		cpu = newCpu;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, CloudResourceManagementPackage.COMPUTE_INSTANCE__CPU,
					oldCpu, cpu));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMemory() {
		return memory;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMemory(int newMemory) {
		int oldMemory = memory;
		memory = newMemory;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					CloudResourceManagementPackage.COMPUTE_INSTANCE__MEMORY, oldMemory, memory));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getOsType() {
		return osType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOsType(String newOsType) {
		String oldOsType = osType;
		osType = newOsType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					CloudResourceManagementPackage.COMPUTE_INSTANCE__OS_TYPE, oldOsType, osType));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case CloudResourceManagementPackage.COMPUTE_INSTANCE__CPU:
			return getCpu();
		case CloudResourceManagementPackage.COMPUTE_INSTANCE__MEMORY:
			return getMemory();
		case CloudResourceManagementPackage.COMPUTE_INSTANCE__OS_TYPE:
			return getOsType();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case CloudResourceManagementPackage.COMPUTE_INSTANCE__CPU:
			setCpu((Integer) newValue);
			return;
		case CloudResourceManagementPackage.COMPUTE_INSTANCE__MEMORY:
			setMemory((Integer) newValue);
			return;
		case CloudResourceManagementPackage.COMPUTE_INSTANCE__OS_TYPE:
			setOsType((String) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case CloudResourceManagementPackage.COMPUTE_INSTANCE__CPU:
			setCpu(CPU_EDEFAULT);
			return;
		case CloudResourceManagementPackage.COMPUTE_INSTANCE__MEMORY:
			setMemory(MEMORY_EDEFAULT);
			return;
		case CloudResourceManagementPackage.COMPUTE_INSTANCE__OS_TYPE:
			setOsType(OS_TYPE_EDEFAULT);
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case CloudResourceManagementPackage.COMPUTE_INSTANCE__CPU:
			return cpu != CPU_EDEFAULT;
		case CloudResourceManagementPackage.COMPUTE_INSTANCE__MEMORY:
			return memory != MEMORY_EDEFAULT;
		case CloudResourceManagementPackage.COMPUTE_INSTANCE__OS_TYPE:
			return OS_TYPE_EDEFAULT == null ? osType != null : !OS_TYPE_EDEFAULT.equals(osType);
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (cpu: ");
		result.append(cpu);
		result.append(", memory: ");
		result.append(memory);
		result.append(", osType: ");
		result.append(osType);
		result.append(')');
		return result.toString();
	}

	// ========================================================================
	// State Machine Integration
	// ========================================================================

	/**
	 * Provision the compute instance.
	 * Transitions from PENDING to RUNNING if resources are available and network is attached.
	 * @generated NOT
	 */
	public void provision() {
		_fsm.provision();
	}

	/**
	 * Start the compute instance.
	 * Transitions from STOPPED to RUNNING.
	 * @generated NOT
	 */
	public void start() {
		_fsm.start();
	}

	/**
	 * Stop the compute instance.
	 * Transitions from RUNNING to STOPPED.
	 * @generated NOT
	 */
	public void stop() {
		_fsm.stop();
	}

	/**
	 * Terminate the compute instance.
	 * Transitions from STOPPED to TERMINATED if no active volumes are attached.
	 * @generated NOT
	 */
	public void terminate() {
		_fsm.terminate();
	}

	/**
	 * Force terminate the compute instance.
	 * Transitions from RUNNING to TERMINATED immediately.
	 * @generated NOT
	 */
	public void forceTerminate() {
		_fsm.forceTerminate();
	}

	/**
	 * Get the current state machine context.
	 * @return the state machine context
	 * @generated NOT
	 */
	public ComputeInstanceContext getContext() {
		return _fsm;
	}

	/**
	 * Get the current state name.
	 * @return the state name (e.g., "PENDING", "RUNNING", "STOPPED", "TERMINATED")
	 * @generated NOT
	 */
	public String getCurrentStateName() {
		return _fsm.getState().getName();
	}

	// ========================================================================
	// Guard Conditions (called by state machine)
	// ========================================================================

	/**
	 * Guard condition: Check if resources are available.
	 * This is referenced in the state machine for the provision transition.
	 * @return true if CPU and memory are allocated (> 0)
	 * @generated NOT
	 */
	public boolean resourcesAvailable() {
		return this.cpu > 0 && this.memory > 0;
	}

	/**
	 * Guard condition: Check if network is attached.
	 * This is referenced in the state machine for the provision transition.
	 * @return true if network is attached (simplified: always true for now)
	 * @generated NOT
	 */
	public boolean networkAttached() {
		// Simplified implementation - in real system would check network configuration
		return true;
	}

	/**
	 * Guard condition: Check if there are no active volumes.
	 * This is referenced in the state machine for the terminate transition.
	 * @return true if no volumes are attached
	 * @generated NOT
	 */
	public boolean noActiveVolumes() {
		return getVolumes().isEmpty();
	}

	// ========================================================================
	// State Entry/Exit Actions (called by state machine)
	// ========================================================================

	/**
	 * Entry action for PENDING state.
	 * Initializes the instance.
	 * @generated NOT
	 */
	public void initializeInstance() {
		System.out.println("[" + getResourceId() + "] Initializing compute instance...");
	}

	/**
	 * Entry action for RUNNING state.
	 * Starts billing for the instance.
	 * @generated NOT
	 */
	public void startBilling() {
		System.out.println("[" + getResourceId() + "] Starting billing at $" + getCostPerHour() + "/hour");
		setState(ResourceState.RUNNING);
	}

	/**
	 * Do action for RUNNING state.
	 * Collects metrics from the running instance.
	 * @generated NOT
	 */
	public void collectMetrics() {
		System.out.println("[" + getResourceId() + "] Collecting metrics (CPU: " + cpu + " cores, Memory: " + memory + " MB)");
	}

	/**
	 * Exit action for RUNNING state.
	 * Stops billing for the instance.
	 * @generated NOT
	 */
	public void stopBilling() {
		System.out.println("[" + getResourceId() + "] Stopping billing");
	}

	/**
	 * Do action for STOPPED state.
	 * Releases compute resources (CPU/memory) while preserving storage.
	 * @generated NOT
	 */
	public void releaseComputeResources() {
		System.out.println("[" + getResourceId() + "] Releasing compute resources (preserving storage)");
		setState(ResourceState.STOPPED);
	}

	/**
	 * Entry action for TERMINATED state.
	 * Releases all resources including storage.
	 * @generated NOT
	 */
	public void releaseAllResources() {
		System.out.println("[" + getResourceId() + "] Releasing all resources");
		setState(ResourceState.TERMINATED);
		// Clear volumes
		getVolumes().clear();
	}

} //ComputeInstanceImpl
