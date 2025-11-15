/**
 */
package cloudmgmt;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Container</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.Container#getImage <em>Image</em>}</li>
 *   <li>{@link cloudmgmt.Container#getPort <em>Port</em>}</li>
 *   <li>{@link cloudmgmt.Container#getMaxMemory <em>Max Memory</em>}</li>
 * </ul>
 *
 * @see cloudmgmt.CloudResourceManagementPackage#getContainer()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='validPort validMaxMemory validImage'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL validPort='self.port &gt;= 1 and self.port &lt;= 65535' validMaxMemory='self.maxMemory &gt;= 128 and self.maxMemory &lt;= 8192' validImage='self.image &lt;&gt; null and self.image.size() &gt; 0'"
 * @generated
 */
public interface Container extends Resource {
	/**
	 * Returns the value of the '<em><b>Image</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Image</em>' attribute.
	 * @see #setImage(String)
	 * @see cloudmgmt.CloudResourceManagementPackage#getContainer_Image()
	 * @model
	 * @generated
	 */
	String getImage();

	/**
	 * Sets the value of the '{@link cloudmgmt.Container#getImage <em>Image</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Image</em>' attribute.
	 * @see #getImage()
	 * @generated
	 */
	void setImage(String value);

	/**
	 * Returns the value of the '<em><b>Port</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Port</em>' attribute.
	 * @see #setPort(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getContainer_Port()
	 * @model
	 * @generated
	 */
	int getPort();

	/**
	 * Sets the value of the '{@link cloudmgmt.Container#getPort <em>Port</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Port</em>' attribute.
	 * @see #getPort()
	 * @generated
	 */
	void setPort(int value);

	/**
	 * Returns the value of the '<em><b>Max Memory</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Memory</em>' attribute.
	 * @see #setMaxMemory(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getContainer_MaxMemory()
	 * @model
	 * @generated
	 */
	int getMaxMemory();

	/**
	 * Sets the value of the '{@link cloudmgmt.Container#getMaxMemory <em>Max Memory</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Memory</em>' attribute.
	 * @see #getMaxMemory()
	 * @generated
	 */
	void setMaxMemory(int value);

} // Container
