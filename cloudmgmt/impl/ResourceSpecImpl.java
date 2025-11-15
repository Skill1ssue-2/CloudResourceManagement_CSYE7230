/**
 */
package cloudmgmt.impl;

import cloudmgmt.CloudResourceManagementPackage;
import cloudmgmt.ResourceSpec;
import cloudmgmt.ResourceType;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Resource Spec</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.impl.ResourceSpecImpl#getResourceType <em>Resource Type</em>}</li>
 *   <li>{@link cloudmgmt.impl.ResourceSpecImpl#getCpu <em>Cpu</em>}</li>
 *   <li>{@link cloudmgmt.impl.ResourceSpecImpl#getMemory <em>Memory</em>}</li>
 *   <li>{@link cloudmgmt.impl.ResourceSpecImpl#getStorageSize <em>Storage Size</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ResourceSpecImpl extends MinimalEObjectImpl.Container implements ResourceSpec {
	/**
	 * The default value of the '{@link #getResourceType() <em>Resource Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getResourceType()
	 * @generated
	 * @ordered
	 */
	protected static final ResourceType RESOURCE_TYPE_EDEFAULT = ResourceType.COMPUTE_INSTANCE;

	/**
	 * The cached value of the '{@link #getResourceType() <em>Resource Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getResourceType()
	 * @generated
	 * @ordered
	 */
	protected ResourceType resourceType = RESOURCE_TYPE_EDEFAULT;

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
	 * The default value of the '{@link #getStorageSize() <em>Storage Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStorageSize()
	 * @generated
	 * @ordered
	 */
	protected static final int STORAGE_SIZE_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getStorageSize() <em>Storage Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStorageSize()
	 * @generated
	 * @ordered
	 */
	protected int storageSize = STORAGE_SIZE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ResourceSpecImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CloudResourceManagementPackage.Literals.RESOURCE_SPEC;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceType getResourceType() {
		return resourceType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setResourceType(ResourceType newResourceType) {
		ResourceType oldResourceType = resourceType;
		resourceType = newResourceType == null ? RESOURCE_TYPE_EDEFAULT : newResourceType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					CloudResourceManagementPackage.RESOURCE_SPEC__RESOURCE_TYPE, oldResourceType, resourceType));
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
			eNotify(new ENotificationImpl(this, Notification.SET, CloudResourceManagementPackage.RESOURCE_SPEC__CPU,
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
			eNotify(new ENotificationImpl(this, Notification.SET, CloudResourceManagementPackage.RESOURCE_SPEC__MEMORY,
					oldMemory, memory));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getStorageSize() {
		return storageSize;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setStorageSize(int newStorageSize) {
		int oldStorageSize = storageSize;
		storageSize = newStorageSize;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					CloudResourceManagementPackage.RESOURCE_SPEC__STORAGE_SIZE, oldStorageSize, storageSize));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case CloudResourceManagementPackage.RESOURCE_SPEC__RESOURCE_TYPE:
			return getResourceType();
		case CloudResourceManagementPackage.RESOURCE_SPEC__CPU:
			return getCpu();
		case CloudResourceManagementPackage.RESOURCE_SPEC__MEMORY:
			return getMemory();
		case CloudResourceManagementPackage.RESOURCE_SPEC__STORAGE_SIZE:
			return getStorageSize();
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
		case CloudResourceManagementPackage.RESOURCE_SPEC__RESOURCE_TYPE:
			setResourceType((ResourceType) newValue);
			return;
		case CloudResourceManagementPackage.RESOURCE_SPEC__CPU:
			setCpu((Integer) newValue);
			return;
		case CloudResourceManagementPackage.RESOURCE_SPEC__MEMORY:
			setMemory((Integer) newValue);
			return;
		case CloudResourceManagementPackage.RESOURCE_SPEC__STORAGE_SIZE:
			setStorageSize((Integer) newValue);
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
		case CloudResourceManagementPackage.RESOURCE_SPEC__RESOURCE_TYPE:
			setResourceType(RESOURCE_TYPE_EDEFAULT);
			return;
		case CloudResourceManagementPackage.RESOURCE_SPEC__CPU:
			setCpu(CPU_EDEFAULT);
			return;
		case CloudResourceManagementPackage.RESOURCE_SPEC__MEMORY:
			setMemory(MEMORY_EDEFAULT);
			return;
		case CloudResourceManagementPackage.RESOURCE_SPEC__STORAGE_SIZE:
			setStorageSize(STORAGE_SIZE_EDEFAULT);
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
		case CloudResourceManagementPackage.RESOURCE_SPEC__RESOURCE_TYPE:
			return resourceType != RESOURCE_TYPE_EDEFAULT;
		case CloudResourceManagementPackage.RESOURCE_SPEC__CPU:
			return cpu != CPU_EDEFAULT;
		case CloudResourceManagementPackage.RESOURCE_SPEC__MEMORY:
			return memory != MEMORY_EDEFAULT;
		case CloudResourceManagementPackage.RESOURCE_SPEC__STORAGE_SIZE:
			return storageSize != STORAGE_SIZE_EDEFAULT;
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
		result.append(" (resourceType: ");
		result.append(resourceType);
		result.append(", cpu: ");
		result.append(cpu);
		result.append(", memory: ");
		result.append(memory);
		result.append(", storageSize: ");
		result.append(storageSize);
		result.append(')');
		return result.toString();
	}

} //ResourceSpecImpl
