/**
 */
package cloudmgmt;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Resource Pool</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.ResourcePool#getPoolId <em>Pool Id</em>}</li>
 *   <li>{@link cloudmgmt.ResourcePool#getMaxResources <em>Max Resources</em>}</li>
 *   <li>{@link cloudmgmt.ResourcePool#getCurrentResources <em>Current Resources</em>}</li>
 *   <li>{@link cloudmgmt.ResourcePool#getBudgetLimit <em>Budget Limit</em>}</li>
 *   <li>{@link cloudmgmt.ResourcePool#getResources <em>Resources</em>}</li>
 * </ul>
 *
 * @see cloudmgmt.CloudResourceManagementPackage#getResourcePool()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='resourceLimit nonNegativeResources budgetPositive resourceCountMatch'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL resourceLimit='self.currentResources &lt;= self.maxResources' nonNegativeResources='self.currentResources &gt;= 0' budgetPositive='self.budgetLimit &gt; 0' resourceCountMatch='self.currentResources = self.resources-&gt;size()'"
 * @generated
 */
public interface ResourcePool extends EObject {
	/**
	 * Returns the value of the '<em><b>Pool Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pool Id</em>' attribute.
	 * @see #setPoolId(String)
	 * @see cloudmgmt.CloudResourceManagementPackage#getResourcePool_PoolId()
	 * @model
	 * @generated
	 */
	String getPoolId();

	/**
	 * Sets the value of the '{@link cloudmgmt.ResourcePool#getPoolId <em>Pool Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pool Id</em>' attribute.
	 * @see #getPoolId()
	 * @generated
	 */
	void setPoolId(String value);

	/**
	 * Returns the value of the '<em><b>Max Resources</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Resources</em>' attribute.
	 * @see #setMaxResources(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getResourcePool_MaxResources()
	 * @model
	 * @generated
	 */
	int getMaxResources();

	/**
	 * Sets the value of the '{@link cloudmgmt.ResourcePool#getMaxResources <em>Max Resources</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Resources</em>' attribute.
	 * @see #getMaxResources()
	 * @generated
	 */
	void setMaxResources(int value);

	/**
	 * Returns the value of the '<em><b>Current Resources</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Current Resources</em>' attribute.
	 * @see #setCurrentResources(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getResourcePool_CurrentResources()
	 * @model
	 * @generated
	 */
	int getCurrentResources();

	/**
	 * Sets the value of the '{@link cloudmgmt.ResourcePool#getCurrentResources <em>Current Resources</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Current Resources</em>' attribute.
	 * @see #getCurrentResources()
	 * @generated
	 */
	void setCurrentResources(int value);

	/**
	 * Returns the value of the '<em><b>Budget Limit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Budget Limit</em>' attribute.
	 * @see #setBudgetLimit(double)
	 * @see cloudmgmt.CloudResourceManagementPackage#getResourcePool_BudgetLimit()
	 * @model
	 * @generated
	 */
	double getBudgetLimit();

	/**
	 * Sets the value of the '{@link cloudmgmt.ResourcePool#getBudgetLimit <em>Budget Limit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Budget Limit</em>' attribute.
	 * @see #getBudgetLimit()
	 * @generated
	 */
	void setBudgetLimit(double value);

	/**
	 * Returns the value of the '<em><b>Resources</b></em>' containment reference list.
	 * The list contents are of type {@link cloudmgmt.Resource}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Resources</em>' containment reference list.
	 * @see cloudmgmt.CloudResourceManagementPackage#getResourcePool_Resources()
	 * @model containment="true"
	 * @generated
	 */
	EList<Resource> getResources();

} // ResourcePool
