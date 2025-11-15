/**
 */
package cloudmgmt.impl;

import cloudmgmt.CloudResourceManagementPackage;
import cloudmgmt.Resource;
import cloudmgmt.ResourcePool;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Resource Pool</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.impl.ResourcePoolImpl#getPoolId <em>Pool Id</em>}</li>
 *   <li>{@link cloudmgmt.impl.ResourcePoolImpl#getMaxResources <em>Max Resources</em>}</li>
 *   <li>{@link cloudmgmt.impl.ResourcePoolImpl#getCurrentResources <em>Current Resources</em>}</li>
 *   <li>{@link cloudmgmt.impl.ResourcePoolImpl#getBudgetLimit <em>Budget Limit</em>}</li>
 *   <li>{@link cloudmgmt.impl.ResourcePoolImpl#getResources <em>Resources</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ResourcePoolImpl extends MinimalEObjectImpl.Container implements ResourcePool {
	/**
	 * The default value of the '{@link #getPoolId() <em>Pool Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPoolId()
	 * @generated
	 * @ordered
	 */
	protected static final String POOL_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getPoolId() <em>Pool Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPoolId()
	 * @generated
	 * @ordered
	 */
	protected String poolId = POOL_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getMaxResources() <em>Max Resources</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxResources()
	 * @generated
	 * @ordered
	 */
	protected static final int MAX_RESOURCES_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getMaxResources() <em>Max Resources</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxResources()
	 * @generated
	 * @ordered
	 */
	protected int maxResources = MAX_RESOURCES_EDEFAULT;

	/**
	 * The default value of the '{@link #getCurrentResources() <em>Current Resources</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCurrentResources()
	 * @generated
	 * @ordered
	 */
	protected static final int CURRENT_RESOURCES_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getCurrentResources() <em>Current Resources</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCurrentResources()
	 * @generated
	 * @ordered
	 */
	protected int currentResources = CURRENT_RESOURCES_EDEFAULT;

	/**
	 * The default value of the '{@link #getBudgetLimit() <em>Budget Limit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBudgetLimit()
	 * @generated
	 * @ordered
	 */
	protected static final double BUDGET_LIMIT_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getBudgetLimit() <em>Budget Limit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBudgetLimit()
	 * @generated
	 * @ordered
	 */
	protected double budgetLimit = BUDGET_LIMIT_EDEFAULT;

	/**
	 * The cached value of the '{@link #getResources() <em>Resources</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getResources()
	 * @generated
	 * @ordered
	 */
	protected EList<Resource> resources;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ResourcePoolImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CloudResourceManagementPackage.Literals.RESOURCE_POOL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getPoolId() {
		return poolId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPoolId(String newPoolId) {
		String oldPoolId = poolId;
		poolId = newPoolId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, CloudResourceManagementPackage.RESOURCE_POOL__POOL_ID,
					oldPoolId, poolId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMaxResources() {
		return maxResources;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaxResources(int newMaxResources) {
		int oldMaxResources = maxResources;
		maxResources = newMaxResources;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					CloudResourceManagementPackage.RESOURCE_POOL__MAX_RESOURCES, oldMaxResources, maxResources));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getCurrentResources() {
		return currentResources;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCurrentResources(int newCurrentResources) {
		int oldCurrentResources = currentResources;
		currentResources = newCurrentResources;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					CloudResourceManagementPackage.RESOURCE_POOL__CURRENT_RESOURCES, oldCurrentResources,
					currentResources));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getBudgetLimit() {
		return budgetLimit;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBudgetLimit(double newBudgetLimit) {
		double oldBudgetLimit = budgetLimit;
		budgetLimit = newBudgetLimit;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					CloudResourceManagementPackage.RESOURCE_POOL__BUDGET_LIMIT, oldBudgetLimit, budgetLimit));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Resource> getResources() {
		if (resources == null) {
			resources = new EObjectContainmentEList<Resource>(Resource.class, this,
					CloudResourceManagementPackage.RESOURCE_POOL__RESOURCES);
		}
		return resources;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case CloudResourceManagementPackage.RESOURCE_POOL__RESOURCES:
			return ((InternalEList<?>) getResources()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case CloudResourceManagementPackage.RESOURCE_POOL__POOL_ID:
			return getPoolId();
		case CloudResourceManagementPackage.RESOURCE_POOL__MAX_RESOURCES:
			return getMaxResources();
		case CloudResourceManagementPackage.RESOURCE_POOL__CURRENT_RESOURCES:
			return getCurrentResources();
		case CloudResourceManagementPackage.RESOURCE_POOL__BUDGET_LIMIT:
			return getBudgetLimit();
		case CloudResourceManagementPackage.RESOURCE_POOL__RESOURCES:
			return getResources();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case CloudResourceManagementPackage.RESOURCE_POOL__POOL_ID:
			setPoolId((String) newValue);
			return;
		case CloudResourceManagementPackage.RESOURCE_POOL__MAX_RESOURCES:
			setMaxResources((Integer) newValue);
			return;
		case CloudResourceManagementPackage.RESOURCE_POOL__CURRENT_RESOURCES:
			setCurrentResources((Integer) newValue);
			return;
		case CloudResourceManagementPackage.RESOURCE_POOL__BUDGET_LIMIT:
			setBudgetLimit((Double) newValue);
			return;
		case CloudResourceManagementPackage.RESOURCE_POOL__RESOURCES:
			getResources().clear();
			getResources().addAll((Collection<? extends Resource>) newValue);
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
		case CloudResourceManagementPackage.RESOURCE_POOL__POOL_ID:
			setPoolId(POOL_ID_EDEFAULT);
			return;
		case CloudResourceManagementPackage.RESOURCE_POOL__MAX_RESOURCES:
			setMaxResources(MAX_RESOURCES_EDEFAULT);
			return;
		case CloudResourceManagementPackage.RESOURCE_POOL__CURRENT_RESOURCES:
			setCurrentResources(CURRENT_RESOURCES_EDEFAULT);
			return;
		case CloudResourceManagementPackage.RESOURCE_POOL__BUDGET_LIMIT:
			setBudgetLimit(BUDGET_LIMIT_EDEFAULT);
			return;
		case CloudResourceManagementPackage.RESOURCE_POOL__RESOURCES:
			getResources().clear();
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
		case CloudResourceManagementPackage.RESOURCE_POOL__POOL_ID:
			return POOL_ID_EDEFAULT == null ? poolId != null : !POOL_ID_EDEFAULT.equals(poolId);
		case CloudResourceManagementPackage.RESOURCE_POOL__MAX_RESOURCES:
			return maxResources != MAX_RESOURCES_EDEFAULT;
		case CloudResourceManagementPackage.RESOURCE_POOL__CURRENT_RESOURCES:
			return currentResources != CURRENT_RESOURCES_EDEFAULT;
		case CloudResourceManagementPackage.RESOURCE_POOL__BUDGET_LIMIT:
			return budgetLimit != BUDGET_LIMIT_EDEFAULT;
		case CloudResourceManagementPackage.RESOURCE_POOL__RESOURCES:
			return resources != null && !resources.isEmpty();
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
		result.append(" (poolId: ");
		result.append(poolId);
		result.append(", maxResources: ");
		result.append(maxResources);
		result.append(", currentResources: ");
		result.append(currentResources);
		result.append(", budgetLimit: ");
		result.append(budgetLimit);
		result.append(')');
		return result.toString();
	}

} //ResourcePoolImpl
