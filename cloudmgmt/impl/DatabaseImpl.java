/**
 */
package cloudmgmt.impl;

import cloudmgmt.CloudResourceManagementPackage;
import cloudmgmt.Database;
import cloudmgmt.DatabaseEngine;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Database</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cloudmgmt.impl.DatabaseImpl#getEngine <em>Engine</em>}</li>
 *   <li>{@link cloudmgmt.impl.DatabaseImpl#getStorageGB <em>Storage GB</em>}</li>
 *   <li>{@link cloudmgmt.impl.DatabaseImpl#getMaxConnections <em>Max Connections</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DatabaseImpl extends ResourceImpl implements Database {
	/**
	 * The default value of the '{@link #getEngine() <em>Engine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEngine()
	 * @generated
	 * @ordered
	 */
	protected static final DatabaseEngine ENGINE_EDEFAULT = DatabaseEngine.MYSQL;

	/**
	 * The cached value of the '{@link #getEngine() <em>Engine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEngine()
	 * @generated
	 * @ordered
	 */
	protected DatabaseEngine engine = ENGINE_EDEFAULT;

	/**
	 * The default value of the '{@link #getStorageGB() <em>Storage GB</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStorageGB()
	 * @generated
	 * @ordered
	 */
	protected static final int STORAGE_GB_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getStorageGB() <em>Storage GB</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStorageGB()
	 * @generated
	 * @ordered
	 */
	protected int storageGB = STORAGE_GB_EDEFAULT;

	/**
	 * The default value of the '{@link #getMaxConnections() <em>Max Connections</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxConnections()
	 * @generated
	 * @ordered
	 */
	protected static final int MAX_CONNECTIONS_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getMaxConnections() <em>Max Connections</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxConnections()
	 * @generated
	 * @ordered
	 */
	protected int maxConnections = MAX_CONNECTIONS_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DatabaseImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CloudResourceManagementPackage.Literals.DATABASE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public DatabaseEngine getEngine() {
		return engine;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEngine(DatabaseEngine newEngine) {
		DatabaseEngine oldEngine = engine;
		engine = newEngine == null ? ENGINE_EDEFAULT : newEngine;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, CloudResourceManagementPackage.DATABASE__ENGINE,
					oldEngine, engine));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getStorageGB() {
		return storageGB;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setStorageGB(int newStorageGB) {
		int oldStorageGB = storageGB;
		storageGB = newStorageGB;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, CloudResourceManagementPackage.DATABASE__STORAGE_GB,
					oldStorageGB, storageGB));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMaxConnections() {
		return maxConnections;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaxConnections(int newMaxConnections) {
		int oldMaxConnections = maxConnections;
		maxConnections = newMaxConnections;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					CloudResourceManagementPackage.DATABASE__MAX_CONNECTIONS, oldMaxConnections, maxConnections));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case CloudResourceManagementPackage.DATABASE__ENGINE:
			return getEngine();
		case CloudResourceManagementPackage.DATABASE__STORAGE_GB:
			return getStorageGB();
		case CloudResourceManagementPackage.DATABASE__MAX_CONNECTIONS:
			return getMaxConnections();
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
		case CloudResourceManagementPackage.DATABASE__ENGINE:
			setEngine((DatabaseEngine) newValue);
			return;
		case CloudResourceManagementPackage.DATABASE__STORAGE_GB:
			setStorageGB((Integer) newValue);
			return;
		case CloudResourceManagementPackage.DATABASE__MAX_CONNECTIONS:
			setMaxConnections((Integer) newValue);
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
		case CloudResourceManagementPackage.DATABASE__ENGINE:
			setEngine(ENGINE_EDEFAULT);
			return;
		case CloudResourceManagementPackage.DATABASE__STORAGE_GB:
			setStorageGB(STORAGE_GB_EDEFAULT);
			return;
		case CloudResourceManagementPackage.DATABASE__MAX_CONNECTIONS:
			setMaxConnections(MAX_CONNECTIONS_EDEFAULT);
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
		case CloudResourceManagementPackage.DATABASE__ENGINE:
			return engine != ENGINE_EDEFAULT;
		case CloudResourceManagementPackage.DATABASE__STORAGE_GB:
			return storageGB != STORAGE_GB_EDEFAULT;
		case CloudResourceManagementPackage.DATABASE__MAX_CONNECTIONS:
			return maxConnections != MAX_CONNECTIONS_EDEFAULT;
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
		result.append(" (engine: ");
		result.append(engine);
		result.append(", storageGB: ");
		result.append(storageGB);
		result.append(", maxConnections: ");
		result.append(maxConnections);
		result.append(')');
		return result.toString();
	}

} //DatabaseImpl
