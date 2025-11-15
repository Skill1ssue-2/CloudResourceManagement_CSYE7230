/**
 */
package cloudmgmt;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Resource</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.Resource#getResourceId <em>Resource Id</em>}</li>
 *   <li>{@link cloudmgmt.Resource#getName <em>Name</em>}</li>
 *   <li>{@link cloudmgmt.Resource#getState <em>State</em>}</li>
 *   <li>{@link cloudmgmt.Resource#getCostPerHour <em>Cost Per Hour</em>}</li>
 *   <li>{@link cloudmgmt.Resource#getVolumes <em>Volumes</em>}</li>
 * </ul>
 *
 * @see cloudmgmt.CloudResourceManagementPackage#getResource()
 * @model abstract="true"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore constraints='validCostPerHour stateNotNull validResourceId uniqueResourceId maxVolumes'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL validCostPerHour='self.costPerHour &gt;= 0.0' stateNotNull='self.state &lt;&gt; null' validResourceId='self.resourceId &lt;&gt; null and self.resourceId.size() &gt; 0' uniqueResourceId='Resource.allInstances()-&gt;forAll(r | r &lt;&gt; self implies r.resourceId &lt;&gt; self.resourceId)' maxVolumes='self.volumes-&gt;size() &lt;= 8'"
 * @generated
 */
public interface Resource extends EObject {
	/**
	 * Returns the value of the '<em><b>Resource Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Resource Id</em>' attribute.
	 * @see #setResourceId(String)
	 * @see cloudmgmt.CloudResourceManagementPackage#getResource_ResourceId()
	 * @model
	 * @generated
	 */
	String getResourceId();

	/**
	 * Sets the value of the '{@link cloudmgmt.Resource#getResourceId <em>Resource Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Resource Id</em>' attribute.
	 * @see #getResourceId()
	 * @generated
	 */
	void setResourceId(String value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see cloudmgmt.CloudResourceManagementPackage#getResource_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link cloudmgmt.Resource#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>State</b></em>' attribute.
	 * The literals are from the enumeration {@link cloudmgmt.ResourceState}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>State</em>' attribute.
	 * @see cloudmgmt.ResourceState
	 * @see #setState(ResourceState)
	 * @see cloudmgmt.CloudResourceManagementPackage#getResource_State()
	 * @model
	 * @generated
	 */
	ResourceState getState();

	/**
	 * Sets the value of the '{@link cloudmgmt.Resource#getState <em>State</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>State</em>' attribute.
	 * @see cloudmgmt.ResourceState
	 * @see #getState()
	 * @generated
	 */
	void setState(ResourceState value);

	/**
	 * Returns the value of the '<em><b>Cost Per Hour</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cost Per Hour</em>' attribute.
	 * @see #setCostPerHour(double)
	 * @see cloudmgmt.CloudResourceManagementPackage#getResource_CostPerHour()
	 * @model
	 * @generated
	 */
	double getCostPerHour();

	/**
	 * Sets the value of the '{@link cloudmgmt.Resource#getCostPerHour <em>Cost Per Hour</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cost Per Hour</em>' attribute.
	 * @see #getCostPerHour()
	 * @generated
	 */
	void setCostPerHour(double value);

	/**
	 * Returns the value of the '<em><b>Volumes</b></em>' reference list.
	 * The list contents are of type {@link cloudmgmt.Volume}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Volumes</em>' reference list.
	 * @see cloudmgmt.CloudResourceManagementPackage#getResource_Volumes()
	 * @model
	 * @generated
	 */
	EList<Volume> getVolumes();

} // Resource
