/**
 */
package cloudmgmt.impl;

import cloudmgmt.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class CloudResourceManagementFactoryImpl extends EFactoryImpl implements CloudResourceManagementFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static CloudResourceManagementFactory init() {
		try {
			CloudResourceManagementFactory theCloudResourceManagementFactory = (CloudResourceManagementFactory) EPackage.Registry.INSTANCE
					.getEFactory(CloudResourceManagementPackage.eNS_URI);
			if (theCloudResourceManagementFactory != null) {
				return theCloudResourceManagementFactory;
			}
		} catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new CloudResourceManagementFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CloudResourceManagementFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
		case CloudResourceManagementPackage.COMPUTE_INSTANCE:
			return createComputeInstance();
		case CloudResourceManagementPackage.CONTAINER:
			return createContainer();
		case CloudResourceManagementPackage.DATABASE:
			return createDatabase();
		case CloudResourceManagementPackage.RESOURCE_POOL:
			return createResourcePool();
		case CloudResourceManagementPackage.AUTO_SCALER:
			return createAutoScaler();
		case CloudResourceManagementPackage.VOLUME:
			return createVolume();
		case CloudResourceManagementPackage.USER:
			return createUser();
		case CloudResourceManagementPackage.RESOURCE_SPEC:
			return createResourceSpec();
		case CloudResourceManagementPackage.COST_CALCULATOR:
			return createCostCalculator();
		default:
			throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
		case CloudResourceManagementPackage.RESOURCE_STATE:
			return createResourceStateFromString(eDataType, initialValue);
		case CloudResourceManagementPackage.VOLUME_TYPE:
			return createVolumeTypeFromString(eDataType, initialValue);
		case CloudResourceManagementPackage.DATABASE_ENGINE:
			return createDatabaseEngineFromString(eDataType, initialValue);
		case CloudResourceManagementPackage.RESOURCE_TYPE:
			return createResourceTypeFromString(eDataType, initialValue);
		case CloudResourceManagementPackage.SCALING_DECISION:
			return createScalingDecisionFromString(eDataType, initialValue);
		default:
			throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
		case CloudResourceManagementPackage.RESOURCE_STATE:
			return convertResourceStateToString(eDataType, instanceValue);
		case CloudResourceManagementPackage.VOLUME_TYPE:
			return convertVolumeTypeToString(eDataType, instanceValue);
		case CloudResourceManagementPackage.DATABASE_ENGINE:
			return convertDatabaseEngineToString(eDataType, instanceValue);
		case CloudResourceManagementPackage.RESOURCE_TYPE:
			return convertResourceTypeToString(eDataType, instanceValue);
		case CloudResourceManagementPackage.SCALING_DECISION:
			return convertScalingDecisionToString(eDataType, instanceValue);
		default:
			throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ComputeInstance createComputeInstance() {
		ComputeInstanceImpl computeInstance = new ComputeInstanceImpl();
		return computeInstance;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public cloudmgmt.Container createContainer() {
		ContainerImpl container = new ContainerImpl();
		return container;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Database createDatabase() {
		DatabaseImpl database = new DatabaseImpl();
		return database;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourcePool createResourcePool() {
		ResourcePoolImpl resourcePool = new ResourcePoolImpl();
		return resourcePool;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AutoScaler createAutoScaler() {
		AutoScalerImpl autoScaler = new AutoScalerImpl();
		return autoScaler;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Volume createVolume() {
		VolumeImpl volume = new VolumeImpl();
		return volume;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public User createUser() {
		UserImpl user = new UserImpl();
		return user;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceSpec createResourceSpec() {
		ResourceSpecImpl resourceSpec = new ResourceSpecImpl();
		return resourceSpec;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CostCalculator createCostCalculator() {
		CostCalculatorImpl costCalculator = new CostCalculatorImpl();
		return costCalculator;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ResourceState createResourceStateFromString(EDataType eDataType, String initialValue) {
		ResourceState result = ResourceState.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertResourceStateToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VolumeType createVolumeTypeFromString(EDataType eDataType, String initialValue) {
		VolumeType result = VolumeType.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertVolumeTypeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public DatabaseEngine createDatabaseEngineFromString(EDataType eDataType, String initialValue) {
		DatabaseEngine result = DatabaseEngine.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertDatabaseEngineToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ResourceType createResourceTypeFromString(EDataType eDataType, String initialValue) {
		ResourceType result = ResourceType.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertResourceTypeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ScalingDecision createScalingDecisionFromString(EDataType eDataType, String initialValue) {
		ScalingDecision result = ScalingDecision.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertScalingDecisionToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CloudResourceManagementPackage getCloudResourceManagementPackage() {
		return (CloudResourceManagementPackage) getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static CloudResourceManagementPackage getPackage() {
		return CloudResourceManagementPackage.eINSTANCE;
	}

} //CloudResourceManagementFactoryImpl
