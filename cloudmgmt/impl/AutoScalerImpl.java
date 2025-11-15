/**
 */
package cloudmgmt.impl;

import cloudmgmt.AutoScaler;
import cloudmgmt.CloudResourceManagementPackage;
import cloudmgmt.ResourcePool;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Auto Scaler</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.impl.AutoScalerImpl#getMinInstances <em>Min Instances</em>}</li>
 *   <li>{@link cloudmgmt.impl.AutoScalerImpl#getMaxInstances <em>Max Instances</em>}</li>
 *   <li>{@link cloudmgmt.impl.AutoScalerImpl#getTargetCPU <em>Target CPU</em>}</li>
 *   <li>{@link cloudmgmt.impl.AutoScalerImpl#getCurrentInstances <em>Current Instances</em>}</li>
 *   <li>{@link cloudmgmt.impl.AutoScalerImpl#getResourcePool <em>Resource Pool</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AutoScalerImpl extends MinimalEObjectImpl.Container implements AutoScaler {
	/**
	 * The default value of the '{@link #getMinInstances() <em>Min Instances</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinInstances()
	 * @generated
	 * @ordered
	 */
	protected static final int MIN_INSTANCES_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getMinInstances() <em>Min Instances</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinInstances()
	 * @generated
	 * @ordered
	 */
	protected int minInstances = MIN_INSTANCES_EDEFAULT;

	/**
	 * The default value of the '{@link #getMaxInstances() <em>Max Instances</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxInstances()
	 * @generated
	 * @ordered
	 */
	protected static final int MAX_INSTANCES_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getMaxInstances() <em>Max Instances</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxInstances()
	 * @generated
	 * @ordered
	 */
	protected int maxInstances = MAX_INSTANCES_EDEFAULT;

	/**
	 * The default value of the '{@link #getTargetCPU() <em>Target CPU</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetCPU()
	 * @generated
	 * @ordered
	 */
	protected static final int TARGET_CPU_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getTargetCPU() <em>Target CPU</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetCPU()
	 * @generated
	 * @ordered
	 */
	protected int targetCPU = TARGET_CPU_EDEFAULT;

	/**
	 * The default value of the '{@link #getCurrentInstances() <em>Current Instances</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCurrentInstances()
	 * @generated
	 * @ordered
	 */
	protected static final int CURRENT_INSTANCES_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getCurrentInstances() <em>Current Instances</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCurrentInstances()
	 * @generated
	 * @ordered
	 */
	protected int currentInstances = CURRENT_INSTANCES_EDEFAULT;

	/**
	 * The cached value of the '{@link #getResourcePool() <em>Resource Pool</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getResourcePool()
	 * @generated
	 * @ordered
	 */
	protected ResourcePool resourcePool;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AutoScalerImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CloudResourceManagementPackage.Literals.AUTO_SCALER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMinInstances() {
		return minInstances;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMinInstances(int newMinInstances) {
		int oldMinInstances = minInstances;
		minInstances = newMinInstances;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					CloudResourceManagementPackage.AUTO_SCALER__MIN_INSTANCES, oldMinInstances, minInstances));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMaxInstances() {
		return maxInstances;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaxInstances(int newMaxInstances) {
		int oldMaxInstances = maxInstances;
		maxInstances = newMaxInstances;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					CloudResourceManagementPackage.AUTO_SCALER__MAX_INSTANCES, oldMaxInstances, maxInstances));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getTargetCPU() {
		return targetCPU;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTargetCPU(int newTargetCPU) {
		int oldTargetCPU = targetCPU;
		targetCPU = newTargetCPU;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					CloudResourceManagementPackage.AUTO_SCALER__TARGET_CPU, oldTargetCPU, targetCPU));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getCurrentInstances() {
		return currentInstances;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCurrentInstances(int newCurrentInstances) {
		int oldCurrentInstances = currentInstances;
		currentInstances = newCurrentInstances;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					CloudResourceManagementPackage.AUTO_SCALER__CURRENT_INSTANCES, oldCurrentInstances,
					currentInstances));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourcePool getResourcePool() {
		if (resourcePool != null && resourcePool.eIsProxy()) {
			InternalEObject oldResourcePool = (InternalEObject) resourcePool;
			resourcePool = (ResourcePool) eResolveProxy(oldResourcePool);
			if (resourcePool != oldResourcePool) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE,
							CloudResourceManagementPackage.AUTO_SCALER__RESOURCE_POOL, oldResourcePool, resourcePool));
			}
		}
		return resourcePool;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ResourcePool basicGetResourcePool() {
		return resourcePool;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setResourcePool(ResourcePool newResourcePool) {
		ResourcePool oldResourcePool = resourcePool;
		resourcePool = newResourcePool;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					CloudResourceManagementPackage.AUTO_SCALER__RESOURCE_POOL, oldResourcePool, resourcePool));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case CloudResourceManagementPackage.AUTO_SCALER__MIN_INSTANCES:
			return getMinInstances();
		case CloudResourceManagementPackage.AUTO_SCALER__MAX_INSTANCES:
			return getMaxInstances();
		case CloudResourceManagementPackage.AUTO_SCALER__TARGET_CPU:
			return getTargetCPU();
		case CloudResourceManagementPackage.AUTO_SCALER__CURRENT_INSTANCES:
			return getCurrentInstances();
		case CloudResourceManagementPackage.AUTO_SCALER__RESOURCE_POOL:
			if (resolve)
				return getResourcePool();
			return basicGetResourcePool();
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
		case CloudResourceManagementPackage.AUTO_SCALER__MIN_INSTANCES:
			setMinInstances((Integer) newValue);
			return;
		case CloudResourceManagementPackage.AUTO_SCALER__MAX_INSTANCES:
			setMaxInstances((Integer) newValue);
			return;
		case CloudResourceManagementPackage.AUTO_SCALER__TARGET_CPU:
			setTargetCPU((Integer) newValue);
			return;
		case CloudResourceManagementPackage.AUTO_SCALER__CURRENT_INSTANCES:
			setCurrentInstances((Integer) newValue);
			return;
		case CloudResourceManagementPackage.AUTO_SCALER__RESOURCE_POOL:
			setResourcePool((ResourcePool) newValue);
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
		case CloudResourceManagementPackage.AUTO_SCALER__MIN_INSTANCES:
			setMinInstances(MIN_INSTANCES_EDEFAULT);
			return;
		case CloudResourceManagementPackage.AUTO_SCALER__MAX_INSTANCES:
			setMaxInstances(MAX_INSTANCES_EDEFAULT);
			return;
		case CloudResourceManagementPackage.AUTO_SCALER__TARGET_CPU:
			setTargetCPU(TARGET_CPU_EDEFAULT);
			return;
		case CloudResourceManagementPackage.AUTO_SCALER__CURRENT_INSTANCES:
			setCurrentInstances(CURRENT_INSTANCES_EDEFAULT);
			return;
		case CloudResourceManagementPackage.AUTO_SCALER__RESOURCE_POOL:
			setResourcePool((ResourcePool) null);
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
		case CloudResourceManagementPackage.AUTO_SCALER__MIN_INSTANCES:
			return minInstances != MIN_INSTANCES_EDEFAULT;
		case CloudResourceManagementPackage.AUTO_SCALER__MAX_INSTANCES:
			return maxInstances != MAX_INSTANCES_EDEFAULT;
		case CloudResourceManagementPackage.AUTO_SCALER__TARGET_CPU:
			return targetCPU != TARGET_CPU_EDEFAULT;
		case CloudResourceManagementPackage.AUTO_SCALER__CURRENT_INSTANCES:
			return currentInstances != CURRENT_INSTANCES_EDEFAULT;
		case CloudResourceManagementPackage.AUTO_SCALER__RESOURCE_POOL:
			return resourcePool != null;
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
		result.append(" (minInstances: ");
		result.append(minInstances);
		result.append(", maxInstances: ");
		result.append(maxInstances);
		result.append(", targetCPU: ");
		result.append(targetCPU);
		result.append(", currentInstances: ");
		result.append(currentInstances);
		result.append(')');
		return result.toString();
	}

} //AutoScalerImpl
