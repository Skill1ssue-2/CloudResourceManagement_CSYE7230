/**
 */
package cloudmgmt;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Auto Scaler</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.AutoScaler#getMinInstances <em>Min Instances</em>}</li>
 *   <li>{@link cloudmgmt.AutoScaler#getMaxInstances <em>Max Instances</em>}</li>
 *   <li>{@link cloudmgmt.AutoScaler#getTargetCPU <em>Target CPU</em>}</li>
 *   <li>{@link cloudmgmt.AutoScaler#getCurrentInstances <em>Current Instances</em>}</li>
 *   <li>{@link cloudmgmt.AutoScaler#getResourcePool <em>Resource Pool</em>}</li>
 * </ul>
 *
 * @see cloudmgmt.CloudResourceManagementPackage#getAutoScaler()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='validBounds maxInstanceLimit validTargetCPU hasResourcePool'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL validBounds='self.minInstances &gt;= 1 and self.minInstances &lt;= self.maxInstances' maxInstanceLimit='self.maxInstances &lt;= 100' validTargetCPU='self.targetCPU &gt;= 10 and self.targetCPU &lt;= 90' hasResourcePool='self.resourcePool &lt;&gt; null'"
 * @generated
 */
public interface AutoScaler extends EObject {
	/**
	 * Returns the value of the '<em><b>Min Instances</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Min Instances</em>' attribute.
	 * @see #setMinInstances(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getAutoScaler_MinInstances()
	 * @model
	 * @generated
	 */
	int getMinInstances();

	/**
	 * Sets the value of the '{@link cloudmgmt.AutoScaler#getMinInstances <em>Min Instances</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Min Instances</em>' attribute.
	 * @see #getMinInstances()
	 * @generated
	 */
	void setMinInstances(int value);

	/**
	 * Returns the value of the '<em><b>Max Instances</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Instances</em>' attribute.
	 * @see #setMaxInstances(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getAutoScaler_MaxInstances()
	 * @model
	 * @generated
	 */
	int getMaxInstances();

	/**
	 * Sets the value of the '{@link cloudmgmt.AutoScaler#getMaxInstances <em>Max Instances</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Instances</em>' attribute.
	 * @see #getMaxInstances()
	 * @generated
	 */
	void setMaxInstances(int value);

	/**
	 * Returns the value of the '<em><b>Target CPU</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target CPU</em>' attribute.
	 * @see #setTargetCPU(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getAutoScaler_TargetCPU()
	 * @model
	 * @generated
	 */
	int getTargetCPU();

	/**
	 * Sets the value of the '{@link cloudmgmt.AutoScaler#getTargetCPU <em>Target CPU</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target CPU</em>' attribute.
	 * @see #getTargetCPU()
	 * @generated
	 */
	void setTargetCPU(int value);

	/**
	 * Returns the value of the '<em><b>Current Instances</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Current Instances</em>' attribute.
	 * @see #setCurrentInstances(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getAutoScaler_CurrentInstances()
	 * @model
	 * @generated
	 */
	int getCurrentInstances();

	/**
	 * Sets the value of the '{@link cloudmgmt.AutoScaler#getCurrentInstances <em>Current Instances</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Current Instances</em>' attribute.
	 * @see #getCurrentInstances()
	 * @generated
	 */
	void setCurrentInstances(int value);

	/**
	 * Returns the value of the '<em><b>Resource Pool</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Resource Pool</em>' reference.
	 * @see #setResourcePool(ResourcePool)
	 * @see cloudmgmt.CloudResourceManagementPackage#getAutoScaler_ResourcePool()
	 * @model
	 * @generated
	 */
	ResourcePool getResourcePool();

	/**
	 * Sets the value of the '{@link cloudmgmt.AutoScaler#getResourcePool <em>Resource Pool</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Resource Pool</em>' reference.
	 * @see #getResourcePool()
	 * @generated
	 */
	void setResourcePool(ResourcePool value);

} // AutoScaler
