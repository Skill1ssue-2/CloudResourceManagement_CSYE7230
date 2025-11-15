/**
 */
package cloudmgmt.impl;

import cloudmgmt.CloudResourceManagementPackage;
import cloudmgmt.Volume;
import cloudmgmt.VolumeType;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Volume</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.impl.VolumeImpl#getVolumeId <em>Volume Id</em>}</li>
 *   <li>{@link cloudmgmt.impl.VolumeImpl#getSize <em>Size</em>}</li>
 *   <li>{@link cloudmgmt.impl.VolumeImpl#getType <em>Type</em>}</li>
 *   <li>{@link cloudmgmt.impl.VolumeImpl#getAttachedTo <em>Attached To</em>}</li>
 * </ul>
 *
 * @generated
 */
public class VolumeImpl extends MinimalEObjectImpl.Container implements Volume {
	/**
	 * The default value of the '{@link #getVolumeId() <em>Volume Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVolumeId()
	 * @generated
	 * @ordered
	 */
	protected static final String VOLUME_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getVolumeId() <em>Volume Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVolumeId()
	 * @generated
	 * @ordered
	 */
	protected String volumeId = VOLUME_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getSize() <em>Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSize()
	 * @generated
	 * @ordered
	 */
	protected static final int SIZE_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getSize() <em>Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSize()
	 * @generated
	 * @ordered
	 */
	protected int size = SIZE_EDEFAULT;

	/**
	 * The default value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected static final VolumeType TYPE_EDEFAULT = VolumeType.SSD;

	/**
	 * The cached value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected VolumeType type = TYPE_EDEFAULT;

	/**
	 * The default value of the '{@link #getAttachedTo() <em>Attached To</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAttachedTo()
	 * @generated
	 * @ordered
	 */
	protected static final String ATTACHED_TO_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getAttachedTo() <em>Attached To</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAttachedTo()
	 * @generated
	 * @ordered
	 */
	protected String attachedTo = ATTACHED_TO_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected VolumeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CloudResourceManagementPackage.Literals.VOLUME;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getVolumeId() {
		return volumeId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setVolumeId(String newVolumeId) {
		String oldVolumeId = volumeId;
		volumeId = newVolumeId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, CloudResourceManagementPackage.VOLUME__VOLUME_ID,
					oldVolumeId, volumeId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getSize() {
		return size;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSize(int newSize) {
		int oldSize = size;
		size = newSize;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, CloudResourceManagementPackage.VOLUME__SIZE, oldSize,
					size));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public VolumeType getType() {
		return type;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setType(VolumeType newType) {
		VolumeType oldType = type;
		type = newType == null ? TYPE_EDEFAULT : newType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, CloudResourceManagementPackage.VOLUME__TYPE, oldType,
					type));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getAttachedTo() {
		return attachedTo;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAttachedTo(String newAttachedTo) {
		String oldAttachedTo = attachedTo;
		attachedTo = newAttachedTo;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, CloudResourceManagementPackage.VOLUME__ATTACHED_TO,
					oldAttachedTo, attachedTo));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case CloudResourceManagementPackage.VOLUME__VOLUME_ID:
			return getVolumeId();
		case CloudResourceManagementPackage.VOLUME__SIZE:
			return getSize();
		case CloudResourceManagementPackage.VOLUME__TYPE:
			return getType();
		case CloudResourceManagementPackage.VOLUME__ATTACHED_TO:
			return getAttachedTo();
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
		case CloudResourceManagementPackage.VOLUME__VOLUME_ID:
			setVolumeId((String) newValue);
			return;
		case CloudResourceManagementPackage.VOLUME__SIZE:
			setSize((Integer) newValue);
			return;
		case CloudResourceManagementPackage.VOLUME__TYPE:
			setType((VolumeType) newValue);
			return;
		case CloudResourceManagementPackage.VOLUME__ATTACHED_TO:
			setAttachedTo((String) newValue);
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
		case CloudResourceManagementPackage.VOLUME__VOLUME_ID:
			setVolumeId(VOLUME_ID_EDEFAULT);
			return;
		case CloudResourceManagementPackage.VOLUME__SIZE:
			setSize(SIZE_EDEFAULT);
			return;
		case CloudResourceManagementPackage.VOLUME__TYPE:
			setType(TYPE_EDEFAULT);
			return;
		case CloudResourceManagementPackage.VOLUME__ATTACHED_TO:
			setAttachedTo(ATTACHED_TO_EDEFAULT);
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
		case CloudResourceManagementPackage.VOLUME__VOLUME_ID:
			return VOLUME_ID_EDEFAULT == null ? volumeId != null : !VOLUME_ID_EDEFAULT.equals(volumeId);
		case CloudResourceManagementPackage.VOLUME__SIZE:
			return size != SIZE_EDEFAULT;
		case CloudResourceManagementPackage.VOLUME__TYPE:
			return type != TYPE_EDEFAULT;
		case CloudResourceManagementPackage.VOLUME__ATTACHED_TO:
			return ATTACHED_TO_EDEFAULT == null ? attachedTo != null : !ATTACHED_TO_EDEFAULT.equals(attachedTo);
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
		result.append(" (volumeId: ");
		result.append(volumeId);
		result.append(", size: ");
		result.append(size);
		result.append(", type: ");
		result.append(type);
		result.append(", attachedTo: ");
		result.append(attachedTo);
		result.append(')');
		return result.toString();
	}

} //VolumeImpl
