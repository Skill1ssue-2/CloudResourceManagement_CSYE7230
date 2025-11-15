/**
 */
package cloudmgmt;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Volume</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.Volume#getVolumeId <em>Volume Id</em>}</li>
 *   <li>{@link cloudmgmt.Volume#getSize <em>Size</em>}</li>
 *   <li>{@link cloudmgmt.Volume#getType <em>Type</em>}</li>
 *   <li>{@link cloudmgmt.Volume#getAttachedTo <em>Attached To</em>}</li>
 * </ul>
 *
 * @see cloudmgmt.CloudResourceManagementPackage#getVolume()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='validSize typeNotNull uniqueVolumeId'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL validSize='self.size &gt;= 1 and self.size &lt;= 10240' typeNotNull='self.type &lt;&gt; null' uniqueVolumeId='Volume.allInstances()-&gt;forAll(v | v &lt;&gt; self implies v.volumeId &lt;&gt; self.volumeId)'"
 * @generated
 */
public interface Volume extends EObject {
	/**
	 * Returns the value of the '<em><b>Volume Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Volume Id</em>' attribute.
	 * @see #setVolumeId(String)
	 * @see cloudmgmt.CloudResourceManagementPackage#getVolume_VolumeId()
	 * @model
	 * @generated
	 */
	String getVolumeId();

	/**
	 * Sets the value of the '{@link cloudmgmt.Volume#getVolumeId <em>Volume Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Volume Id</em>' attribute.
	 * @see #getVolumeId()
	 * @generated
	 */
	void setVolumeId(String value);

	/**
	 * Returns the value of the '<em><b>Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Size</em>' attribute.
	 * @see #setSize(int)
	 * @see cloudmgmt.CloudResourceManagementPackage#getVolume_Size()
	 * @model
	 * @generated
	 */
	int getSize();

	/**
	 * Sets the value of the '{@link cloudmgmt.Volume#getSize <em>Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Size</em>' attribute.
	 * @see #getSize()
	 * @generated
	 */
	void setSize(int value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The literals are from the enumeration {@link cloudmgmt.VolumeType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see cloudmgmt.VolumeType
	 * @see #setType(VolumeType)
	 * @see cloudmgmt.CloudResourceManagementPackage#getVolume_Type()
	 * @model
	 * @generated
	 */
	VolumeType getType();

	/**
	 * Sets the value of the '{@link cloudmgmt.Volume#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see cloudmgmt.VolumeType
	 * @see #getType()
	 * @generated
	 */
	void setType(VolumeType value);

	/**
	 * Returns the value of the '<em><b>Attached To</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Attached To</em>' attribute.
	 * @see #setAttachedTo(String)
	 * @see cloudmgmt.CloudResourceManagementPackage#getVolume_AttachedTo()
	 * @model
	 * @generated
	 */
	String getAttachedTo();

	/**
	 * Sets the value of the '{@link cloudmgmt.Volume#getAttachedTo <em>Attached To</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Attached To</em>' attribute.
	 * @see #getAttachedTo()
	 * @generated
	 */
	void setAttachedTo(String value);

} // Volume
