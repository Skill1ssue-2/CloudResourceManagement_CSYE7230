/**
 */
package cloudmgmt;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Compute Instance</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.ComputeInstance#getCpu <em>Cpu</em>}</li>
 *   <li>{@link cloudmgmt.ComputeInstance#getMemory <em>Memory</em>}</li>
 *   <li>{@link cloudmgmt.ComputeInstance#getOsType <em>Os Type</em>}</li>
 * </ul>
 *
 * @see cloudmgmt.CloudResourceManagementPackage#getComputeInstance()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='validCPU validMemory runningRequiresResources terminatedNoVolumes'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL validCPU='self.cpu &gt;= 1 and self.cpu &lt;= 96' validMemory='self.memory &gt;= 512 and self.memory mod 512 = 0' runningRequiresResources='self.state = ResourceState::RUNNING implies (self.cpu &gt; 0 and self.memory &gt; 0)' terminatedNoVolumes='self.state = ResourceState::TERMINATED implies self.volumes-&gt;isEmpty()'"
 * @generated
 */
public interface ComputeInstance extends Resource {
	/**
	 * Returns the value of the '<em><b>Cpu</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cpu</em>' attribute.
	 * @see #setCpu(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getComputeInstance_Cpu()
	 * @model
	 * @generated
	 */
	int getCpu();

	/**
	 * Sets the value of the '{@link cloudmgmt.ComputeInstance#getCpu <em>Cpu</em>}' attribute.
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
	 * @see cloudmgmt.CloudResourceManagementPackage#getComputeInstance_Memory()
	 * @model
	 * @generated
	 */
	int getMemory();

	/**
	 * Sets the value of the '{@link cloudmgmt.ComputeInstance#getMemory <em>Memory</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Memory</em>' attribute.
	 * @see #getMemory()
	 * @generated
	 */
	void setMemory(int value);

	/**
	 * Returns the value of the '<em><b>Os Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Os Type</em>' attribute.
	 * @see #setOsType(String)
	 * @see cloudmgmt.CloudResourceManagementPackage#getComputeInstance_OsType()
	 * @model
	 * @generated
	 */
	String getOsType();

	/**
	 * Sets the value of the '{@link cloudmgmt.ComputeInstance#getOsType <em>Os Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Os Type</em>' attribute.
	 * @see #getOsType()
	 * @generated
	 */
	void setOsType(String value);

} // ComputeInstance
