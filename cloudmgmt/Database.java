/**
 */
package cloudmgmt;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Database</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.Database#getEngine <em>Engine</em>}</li>
 *   <li>{@link cloudmgmt.Database#getStorageGB <em>Storage GB</em>}</li>
 *   <li>{@link cloudmgmt.Database#getMaxConnections <em>Max Connections</em>}</li>
 * </ul>
 *
 * @see cloudmgmt.CloudResourceManagementPackage#getDatabase()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='validStorage validConnections engineNotNull'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL validStorage='self.storageGB &gt;= 10 and self.storageGB &lt;= 10000' validConnections='self.maxConnections &gt;= 1 and self.maxConnections &lt;= 1000' engineNotNull='self.engine &lt;&gt; null'"
 * @generated
 */
public interface Database extends Resource {
	/**
	 * Returns the value of the '<em><b>Engine</b></em>' attribute.
	 * The literals are from the enumeration {@link cloudmgmt.DatabaseEngine}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Engine</em>' attribute.
	 * @see cloudmgmt.DatabaseEngine
	 * @see #setEngine(DatabaseEngine)
	 * @see cloudmgmt.CloudResourceManagementPackage#getDatabase_Engine()
	 * @model
	 * @generated
	 */
	DatabaseEngine getEngine();

	/**
	 * Sets the value of the '{@link cloudmgmt.Database#getEngine <em>Engine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Engine</em>' attribute.
	 * @see cloudmgmt.DatabaseEngine
	 * @see #getEngine()
	 * @generated
	 */
	void setEngine(DatabaseEngine value);

	/**
	 * Returns the value of the '<em><b>Storage GB</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Storage GB</em>' attribute.
	 * @see #setStorageGB(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getDatabase_StorageGB()
	 * @model
	 * @generated
	 */
	int getStorageGB();

	/**
	 * Sets the value of the '{@link cloudmgmt.Database#getStorageGB <em>Storage GB</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Storage GB</em>' attribute.
	 * @see #getStorageGB()
	 * @generated
	 */
	void setStorageGB(int value);

	/**
	 * Returns the value of the '<em><b>Max Connections</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Connections</em>' attribute.
	 * @see #setMaxConnections(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getDatabase_MaxConnections()
	 * @model
	 * @generated
	 */
	int getMaxConnections();

	/**
	 * Sets the value of the '{@link cloudmgmt.Database#getMaxConnections <em>Max Connections</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Connections</em>' attribute.
	 * @see #getMaxConnections()
	 * @generated
	 */
	void setMaxConnections(int value);

} // Database
