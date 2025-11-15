/**
 */
package cloudmgmt;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Resource Spec</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.ResourceSpec#getResourceType <em>Resource Type</em>}</li>
 *   <li>{@link cloudmgmt.ResourceSpec#getCpu <em>Cpu</em>}</li>
 *   <li>{@link cloudmgmt.ResourceSpec#getMemory <em>Memory</em>}</li>
 *   <li>{@link cloudmgmt.ResourceSpec#getStorageSize <em>Storage Size</em>}</li>
 * </ul>
 *
 * @see cloudmgmt.CloudResourceManagementPackage#getResourceSpec()
 * @model
 * @generated
 */
public interface ResourceSpec extends EObject {
	/**
	 * Returns the value of the '<em><b>Resource Type</b></em>' attribute.
	 * The literals are from the enumeration {@link cloudmgmt.ResourceType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Resource Type</em>' attribute.
	 * @see cloudmgmt.ResourceType
	 * @see #setResourceType(ResourceType)
	 * @see cloudmgmt.CloudResourceManagementPackage#getResourceSpec_ResourceType()
	 * @model
	 * @generated
	 */
	ResourceType getResourceType();

	/**
	 * Sets the value of the '{@link cloudmgmt.ResourceSpec#getResourceType <em>Resource Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Resource Type</em>' attribute.
	 * @see cloudmgmt.ResourceType
	 * @see #getResourceType()
	 * @generated
	 */
	void setResourceType(ResourceType value);

	/**
	 * Returns the value of the '<em><b>Cpu</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cpu</em>' attribute.
	 * @see #setCpu(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getResourceSpec_Cpu()
	 * @model
	 * @generated
	 */
	int getCpu();

	/**
	 * Sets the value of the '{@link cloudmgmt.ResourceSpec#getCpu <em>Cpu</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cpu</em>' attribute.
	 * @see #getCpu()
	 * @generated
	 */
	void setCpu(int value);

	/**
	 * Returns the value of the '<em><b>Memory</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Memory</em>' attribute.
	 * @see #setMemory(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getResourceSpec_Memory()
	 * @model
	 * @generated
	 */
	int getMemory();

	/**
	 * Sets the value of the '{@link cloudmgmt.ResourceSpec#getMemory <em>Memory</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Memory</em>' attribute.
	 * @see #getMemory()
	 * @generated
	 */
	void setMemory(int value);

	/**
	 * Returns the value of the '<em><b>Storage Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Storage Size</em>' attribute.
	 * @see #setStorageSize(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getResourceSpec_StorageSize()
	 * @model
	 * @generated
	 */
	int getStorageSize();

	/**
	 * Sets the value of the '{@link cloudmgmt.ResourceSpec#getStorageSize <em>Storage Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Storage Size</em>' attribute.
	 * @see #getStorageSize()
	 * @generated
	 */
	void setStorageSize(int value);

} // ResourceSpec
