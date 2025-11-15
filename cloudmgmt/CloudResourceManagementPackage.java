/**
 */
package cloudmgmt;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see cloudmgmt.CloudResourceManagementFactory
 * @model kind="package"
 * @generated
 */
public interface CloudResourceManagementPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "cloudmgmt";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://cloudmgmt/1.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "cloudmgmt";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	CloudResourceManagementPackage eINSTANCE = cloudmgmt.impl.CloudResourceManagementPackageImpl.init();

	/**
	 * The meta object id for the '{@link cloudmgmt.impl.ResourceImpl <em>Resource</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.impl.ResourceImpl
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getResource()
	 * @generated
	 */
	int RESOURCE = 0;

	/**
	 * The feature id for the '<em><b>Resource Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE__RESOURCE_ID = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE__NAME = 1;

	/**
	 * The feature id for the '<em><b>State</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE__STATE = 2;

	/**
	 * The feature id for the '<em><b>Cost Per Hour</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE__COST_PER_HOUR = 3;

	/**
	 * The feature id for the '<em><b>Volumes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE__VOLUMES = 4;

	/**
	 * The number of structural features of the '<em>Resource</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Resource</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cloudmgmt.impl.ComputeInstanceImpl <em>Compute Instance</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.impl.ComputeInstanceImpl
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getComputeInstance()
	 * @generated
	 */
	int COMPUTE_INSTANCE = 1;

	/**
	 * The feature id for the '<em><b>Resource Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPUTE_INSTANCE__RESOURCE_ID = RESOURCE__RESOURCE_ID;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPUTE_INSTANCE__NAME = RESOURCE__NAME;

	/**
	 * The feature id for the '<em><b>State</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPUTE_INSTANCE__STATE = RESOURCE__STATE;

	/**
	 * The feature id for the '<em><b>Cost Per Hour</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPUTE_INSTANCE__COST_PER_HOUR = RESOURCE__COST_PER_HOUR;

	/**
	 * The feature id for the '<em><b>Volumes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPUTE_INSTANCE__VOLUMES = RESOURCE__VOLUMES;

	/**
	 * The feature id for the '<em><b>Cpu</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPUTE_INSTANCE__CPU = RESOURCE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Memory</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPUTE_INSTANCE__MEMORY = RESOURCE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Os Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPUTE_INSTANCE__OS_TYPE = RESOURCE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Compute Instance</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPUTE_INSTANCE_FEATURE_COUNT = RESOURCE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Compute Instance</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPUTE_INSTANCE_OPERATION_COUNT = RESOURCE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cloudmgmt.impl.ContainerImpl <em>Container</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.impl.ContainerImpl
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getContainer()
	 * @generated
	 */
	int CONTAINER = 2;

	/**
	 * The feature id for the '<em><b>Resource Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__RESOURCE_ID = RESOURCE__RESOURCE_ID;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__NAME = RESOURCE__NAME;

	/**
	 * The feature id for the '<em><b>State</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__STATE = RESOURCE__STATE;

	/**
	 * The feature id for the '<em><b>Cost Per Hour</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__COST_PER_HOUR = RESOURCE__COST_PER_HOUR;

	/**
	 * The feature id for the '<em><b>Volumes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__VOLUMES = RESOURCE__VOLUMES;

	/**
	 * The feature id for the '<em><b>Image</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__IMAGE = RESOURCE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Port</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__PORT = RESOURCE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Max Memory</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__MAX_MEMORY = RESOURCE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Container</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER_FEATURE_COUNT = RESOURCE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Container</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER_OPERATION_COUNT = RESOURCE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cloudmgmt.impl.DatabaseImpl <em>Database</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.impl.DatabaseImpl
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getDatabase()
	 * @generated
	 */
	int DATABASE = 3;

	/**
	 * The feature id for the '<em><b>Resource Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATABASE__RESOURCE_ID = RESOURCE__RESOURCE_ID;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATABASE__NAME = RESOURCE__NAME;

	/**
	 * The feature id for the '<em><b>State</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATABASE__STATE = RESOURCE__STATE;

	/**
	 * The feature id for the '<em><b>Cost Per Hour</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATABASE__COST_PER_HOUR = RESOURCE__COST_PER_HOUR;

	/**
	 * The feature id for the '<em><b>Volumes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATABASE__VOLUMES = RESOURCE__VOLUMES;

	/**
	 * The feature id for the '<em><b>Engine</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATABASE__ENGINE = RESOURCE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Storage GB</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATABASE__STORAGE_GB = RESOURCE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Max Connections</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATABASE__MAX_CONNECTIONS = RESOURCE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Database</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATABASE_FEATURE_COUNT = RESOURCE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Database</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATABASE_OPERATION_COUNT = RESOURCE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cloudmgmt.impl.ResourcePoolImpl <em>Resource Pool</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.impl.ResourcePoolImpl
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getResourcePool()
	 * @generated
	 */
	int RESOURCE_POOL = 4;

	/**
	 * The feature id for the '<em><b>Pool Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_POOL__POOL_ID = 0;

	/**
	 * The feature id for the '<em><b>Max Resources</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_POOL__MAX_RESOURCES = 1;

	/**
	 * The feature id for the '<em><b>Current Resources</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_POOL__CURRENT_RESOURCES = 2;

	/**
	 * The feature id for the '<em><b>Budget Limit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_POOL__BUDGET_LIMIT = 3;

	/**
	 * The feature id for the '<em><b>Resources</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_POOL__RESOURCES = 4;

	/**
	 * The number of structural features of the '<em>Resource Pool</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_POOL_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Resource Pool</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_POOL_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cloudmgmt.impl.AutoScalerImpl <em>Auto Scaler</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.impl.AutoScalerImpl
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getAutoScaler()
	 * @generated
	 */
	int AUTO_SCALER = 5;

	/**
	 * The feature id for the '<em><b>Min Instances</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTO_SCALER__MIN_INSTANCES = 0;

	/**
	 * The feature id for the '<em><b>Max Instances</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTO_SCALER__MAX_INSTANCES = 1;

	/**
	 * The feature id for the '<em><b>Target CPU</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTO_SCALER__TARGET_CPU = 2;

	/**
	 * The feature id for the '<em><b>Current Instances</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTO_SCALER__CURRENT_INSTANCES = 3;

	/**
	 * The feature id for the '<em><b>Resource Pool</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTO_SCALER__RESOURCE_POOL = 4;

	/**
	 * The number of structural features of the '<em>Auto Scaler</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTO_SCALER_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Auto Scaler</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTO_SCALER_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cloudmgmt.impl.VolumeImpl <em>Volume</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.impl.VolumeImpl
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getVolume()
	 * @generated
	 */
	int VOLUME = 6;

	/**
	 * The feature id for the '<em><b>Volume Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VOLUME__VOLUME_ID = 0;

	/**
	 * The feature id for the '<em><b>Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VOLUME__SIZE = 1;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VOLUME__TYPE = 2;

	/**
	 * The feature id for the '<em><b>Attached To</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VOLUME__ATTACHED_TO = 3;

	/**
	 * The number of structural features of the '<em>Volume</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VOLUME_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Volume</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VOLUME_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cloudmgmt.impl.UserImpl <em>User</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.impl.UserImpl
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getUser()
	 * @generated
	 */
	int USER = 7;

	/**
	 * The feature id for the '<em><b>User Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER__USER_ID = 0;

	/**
	 * The feature id for the '<em><b>Email</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER__EMAIL = 1;

	/**
	 * The feature id for the '<em><b>Resources</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER__RESOURCES = 2;

	/**
	 * The number of structural features of the '<em>User</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>User</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cloudmgmt.impl.ResourceSpecImpl <em>Resource Spec</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.impl.ResourceSpecImpl
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getResourceSpec()
	 * @generated
	 */
	int RESOURCE_SPEC = 8;

	/**
	 * The feature id for the '<em><b>Resource Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_SPEC__RESOURCE_TYPE = 0;

	/**
	 * The feature id for the '<em><b>Cpu</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_SPEC__CPU = 1;

	/**
	 * The feature id for the '<em><b>Memory</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_SPEC__MEMORY = 2;

	/**
	 * The feature id for the '<em><b>Storage Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_SPEC__STORAGE_SIZE = 3;

	/**
	 * The number of structural features of the '<em>Resource Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_SPEC_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Resource Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_SPEC_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cloudmgmt.impl.CostCalculatorImpl <em>Cost Calculator</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.impl.CostCalculatorImpl
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getCostCalculator()
	 * @generated
	 */
	int COST_CALCULATOR = 9;

	/**
	 * The number of structural features of the '<em>Cost Calculator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COST_CALCULATOR_FEATURE_COUNT = 0;

	/**
	 * The number of operations of the '<em>Cost Calculator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COST_CALCULATOR_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cloudmgmt.ResourceState <em>Resource State</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.ResourceState
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getResourceState()
	 * @generated
	 */
	int RESOURCE_STATE = 10;

	/**
	 * The meta object id for the '{@link cloudmgmt.VolumeType <em>Volume Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.VolumeType
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getVolumeType()
	 * @generated
	 */
	int VOLUME_TYPE = 11;

	/**
	 * The meta object id for the '{@link cloudmgmt.DatabaseEngine <em>Database Engine</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.DatabaseEngine
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getDatabaseEngine()
	 * @generated
	 */
	int DATABASE_ENGINE = 12;

	/**
	 * The meta object id for the '{@link cloudmgmt.ResourceType <em>Resource Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.ResourceType
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getResourceType()
	 * @generated
	 */
	int RESOURCE_TYPE = 13;

	/**
	 * The meta object id for the '{@link cloudmgmt.ScalingDecision <em>Scaling Decision</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cloudmgmt.ScalingDecision
	 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getScalingDecision()
	 * @generated
	 */
	int SCALING_DECISION = 14;

	/**
	 * Returns the meta object for class '{@link cloudmgmt.Resource <em>Resource</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Resource</em>'.
	 * @see cloudmgmt.Resource
	 * @generated
	 */
	EClass getResource();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Resource#getResourceId <em>Resource Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Resource Id</em>'.
	 * @see cloudmgmt.Resource#getResourceId()
	 * @see #getResource()
	 * @generated
	 */
	EAttribute getResource_ResourceId();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Resource#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cloudmgmt.Resource#getName()
	 * @see #getResource()
	 * @generated
	 */
	EAttribute getResource_Name();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Resource#getState <em>State</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>State</em>'.
	 * @see cloudmgmt.Resource#getState()
	 * @see #getResource()
	 * @generated
	 */
	EAttribute getResource_State();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Resource#getCostPerHour <em>Cost Per Hour</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cost Per Hour</em>'.
	 * @see cloudmgmt.Resource#getCostPerHour()
	 * @see #getResource()
	 * @generated
	 */
	EAttribute getResource_CostPerHour();

	/**
	 * Returns the meta object for the reference list '{@link cloudmgmt.Resource#getVolumes <em>Volumes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Volumes</em>'.
	 * @see cloudmgmt.Resource#getVolumes()
	 * @see #getResource()
	 * @generated
	 */
	EReference getResource_Volumes();

	/**
	 * Returns the meta object for class '{@link cloudmgmt.ComputeInstance <em>Compute Instance</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Compute Instance</em>'.
	 * @see cloudmgmt.ComputeInstance
	 * @generated
	 */
	EClass getComputeInstance();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.ComputeInstance#getCpu <em>Cpu</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cpu</em>'.
	 * @see cloudmgmt.ComputeInstance#getCpu()
	 * @see #getComputeInstance()
	 * @generated
	 */
	EAttribute getComputeInstance_Cpu();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.ComputeInstance#getMemory <em>Memory</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Memory</em>'.
	 * @see cloudmgmt.ComputeInstance#getMemory()
	 * @see #getComputeInstance()
	 * @generated
	 */
	EAttribute getComputeInstance_Memory();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.ComputeInstance#getOsType <em>Os Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Os Type</em>'.
	 * @see cloudmgmt.ComputeInstance#getOsType()
	 * @see #getComputeInstance()
	 * @generated
	 */
	EAttribute getComputeInstance_OsType();

	/**
	 * Returns the meta object for class '{@link cloudmgmt.Container <em>Container</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Container</em>'.
	 * @see cloudmgmt.Container
	 * @generated
	 */
	EClass getContainer();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Container#getImage <em>Image</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Image</em>'.
	 * @see cloudmgmt.Container#getImage()
	 * @see #getContainer()
	 * @generated
	 */
	EAttribute getContainer_Image();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Container#getPort <em>Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Port</em>'.
	 * @see cloudmgmt.Container#getPort()
	 * @see #getContainer()
	 * @generated
	 */
	EAttribute getContainer_Port();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Container#getMaxMemory <em>Max Memory</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Memory</em>'.
	 * @see cloudmgmt.Container#getMaxMemory()
	 * @see #getContainer()
	 * @generated
	 */
	EAttribute getContainer_MaxMemory();

	/**
	 * Returns the meta object for class '{@link cloudmgmt.Database <em>Database</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Database</em>'.
	 * @see cloudmgmt.Database
	 * @generated
	 */
	EClass getDatabase();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Database#getEngine <em>Engine</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Engine</em>'.
	 * @see cloudmgmt.Database#getEngine()
	 * @see #getDatabase()
	 * @generated
	 */
	EAttribute getDatabase_Engine();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Database#getStorageGB <em>Storage GB</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Storage GB</em>'.
	 * @see cloudmgmt.Database#getStorageGB()
	 * @see #getDatabase()
	 * @generated
	 */
	EAttribute getDatabase_StorageGB();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Database#getMaxConnections <em>Max Connections</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Connections</em>'.
	 * @see cloudmgmt.Database#getMaxConnections()
	 * @see #getDatabase()
	 * @generated
	 */
	EAttribute getDatabase_MaxConnections();

	/**
	 * Returns the meta object for class '{@link cloudmgmt.ResourcePool <em>Resource Pool</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Resource Pool</em>'.
	 * @see cloudmgmt.ResourcePool
	 * @generated
	 */
	EClass getResourcePool();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.ResourcePool#getPoolId <em>Pool Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Pool Id</em>'.
	 * @see cloudmgmt.ResourcePool#getPoolId()
	 * @see #getResourcePool()
	 * @generated
	 */
	EAttribute getResourcePool_PoolId();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.ResourcePool#getMaxResources <em>Max Resources</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Resources</em>'.
	 * @see cloudmgmt.ResourcePool#getMaxResources()
	 * @see #getResourcePool()
	 * @generated
	 */
	EAttribute getResourcePool_MaxResources();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.ResourcePool#getCurrentResources <em>Current Resources</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Current Resources</em>'.
	 * @see cloudmgmt.ResourcePool#getCurrentResources()
	 * @see #getResourcePool()
	 * @generated
	 */
	EAttribute getResourcePool_CurrentResources();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.ResourcePool#getBudgetLimit <em>Budget Limit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Budget Limit</em>'.
	 * @see cloudmgmt.ResourcePool#getBudgetLimit()
	 * @see #getResourcePool()
	 * @generated
	 */
	EAttribute getResourcePool_BudgetLimit();

	/**
	 * Returns the meta object for the containment reference list '{@link cloudmgmt.ResourcePool#getResources <em>Resources</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Resources</em>'.
	 * @see cloudmgmt.ResourcePool#getResources()
	 * @see #getResourcePool()
	 * @generated
	 */
	EReference getResourcePool_Resources();

	/**
	 * Returns the meta object for class '{@link cloudmgmt.AutoScaler <em>Auto Scaler</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Auto Scaler</em>'.
	 * @see cloudmgmt.AutoScaler
	 * @generated
	 */
	EClass getAutoScaler();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.AutoScaler#getMinInstances <em>Min Instances</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Min Instances</em>'.
	 * @see cloudmgmt.AutoScaler#getMinInstances()
	 * @see #getAutoScaler()
	 * @generated
	 */
	EAttribute getAutoScaler_MinInstances();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.AutoScaler#getMaxInstances <em>Max Instances</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Instances</em>'.
	 * @see cloudmgmt.AutoScaler#getMaxInstances()
	 * @see #getAutoScaler()
	 * @generated
	 */
	EAttribute getAutoScaler_MaxInstances();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.AutoScaler#getTargetCPU <em>Target CPU</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Target CPU</em>'.
	 * @see cloudmgmt.AutoScaler#getTargetCPU()
	 * @see #getAutoScaler()
	 * @generated
	 */
	EAttribute getAutoScaler_TargetCPU();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.AutoScaler#getCurrentInstances <em>Current Instances</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Current Instances</em>'.
	 * @see cloudmgmt.AutoScaler#getCurrentInstances()
	 * @see #getAutoScaler()
	 * @generated
	 */
	EAttribute getAutoScaler_CurrentInstances();

	/**
	 * Returns the meta object for the reference '{@link cloudmgmt.AutoScaler#getResourcePool <em>Resource Pool</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Resource Pool</em>'.
	 * @see cloudmgmt.AutoScaler#getResourcePool()
	 * @see #getAutoScaler()
	 * @generated
	 */
	EReference getAutoScaler_ResourcePool();

	/**
	 * Returns the meta object for class '{@link cloudmgmt.Volume <em>Volume</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Volume</em>'.
	 * @see cloudmgmt.Volume
	 * @generated
	 */
	EClass getVolume();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Volume#getVolumeId <em>Volume Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Volume Id</em>'.
	 * @see cloudmgmt.Volume#getVolumeId()
	 * @see #getVolume()
	 * @generated
	 */
	EAttribute getVolume_VolumeId();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Volume#getSize <em>Size</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Size</em>'.
	 * @see cloudmgmt.Volume#getSize()
	 * @see #getVolume()
	 * @generated
	 */
	EAttribute getVolume_Size();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Volume#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see cloudmgmt.Volume#getType()
	 * @see #getVolume()
	 * @generated
	 */
	EAttribute getVolume_Type();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.Volume#getAttachedTo <em>Attached To</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Attached To</em>'.
	 * @see cloudmgmt.Volume#getAttachedTo()
	 * @see #getVolume()
	 * @generated
	 */
	EAttribute getVolume_AttachedTo();

	/**
	 * Returns the meta object for class '{@link cloudmgmt.User <em>User</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>User</em>'.
	 * @see cloudmgmt.User
	 * @generated
	 */
	EClass getUser();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.User#getUserId <em>User Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>User Id</em>'.
	 * @see cloudmgmt.User#getUserId()
	 * @see #getUser()
	 * @generated
	 */
	EAttribute getUser_UserId();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.User#getEmail <em>Email</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Email</em>'.
	 * @see cloudmgmt.User#getEmail()
	 * @see #getUser()
	 * @generated
	 */
	EAttribute getUser_Email();

	/**
	 * Returns the meta object for the reference list '{@link cloudmgmt.User#getResources <em>Resources</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Resources</em>'.
	 * @see cloudmgmt.User#getResources()
	 * @see #getUser()
	 * @generated
	 */
	EReference getUser_Resources();

	/**
	 * Returns the meta object for class '{@link cloudmgmt.ResourceSpec <em>Resource Spec</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Resource Spec</em>'.
	 * @see cloudmgmt.ResourceSpec
	 * @generated
	 */
	EClass getResourceSpec();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.ResourceSpec#getResourceType <em>Resource Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Resource Type</em>'.
	 * @see cloudmgmt.ResourceSpec#getResourceType()
	 * @see #getResourceSpec()
	 * @generated
	 */
	EAttribute getResourceSpec_ResourceType();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.ResourceSpec#getCpu <em>Cpu</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cpu</em>'.
	 * @see cloudmgmt.ResourceSpec#getCpu()
	 * @see #getResourceSpec()
	 * @generated
	 */
	EAttribute getResourceSpec_Cpu();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.ResourceSpec#getMemory <em>Memory</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Memory</em>'.
	 * @see cloudmgmt.ResourceSpec#getMemory()
	 * @see #getResourceSpec()
	 * @generated
	 */
	EAttribute getResourceSpec_Memory();

	/**
	 * Returns the meta object for the attribute '{@link cloudmgmt.ResourceSpec#getStorageSize <em>Storage Size</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Storage Size</em>'.
	 * @see cloudmgmt.ResourceSpec#getStorageSize()
	 * @see #getResourceSpec()
	 * @generated
	 */
	EAttribute getResourceSpec_StorageSize();

	/**
	 * Returns the meta object for class '{@link cloudmgmt.CostCalculator <em>Cost Calculator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Cost Calculator</em>'.
	 * @see cloudmgmt.CostCalculator
	 * @generated
	 */
	EClass getCostCalculator();

	/**
	 * Returns the meta object for enum '{@link cloudmgmt.ResourceState <em>Resource State</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Resource State</em>'.
	 * @see cloudmgmt.ResourceState
	 * @generated
	 */
	EEnum getResourceState();

	/**
	 * Returns the meta object for enum '{@link cloudmgmt.VolumeType <em>Volume Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Volume Type</em>'.
	 * @see cloudmgmt.VolumeType
	 * @generated
	 */
	EEnum getVolumeType();

	/**
	 * Returns the meta object for enum '{@link cloudmgmt.DatabaseEngine <em>Database Engine</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Database Engine</em>'.
	 * @see cloudmgmt.DatabaseEngine
	 * @generated
	 */
	EEnum getDatabaseEngine();

	/**
	 * Returns the meta object for enum '{@link cloudmgmt.ResourceType <em>Resource Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Resource Type</em>'.
	 * @see cloudmgmt.ResourceType
	 * @generated
	 */
	EEnum getResourceType();

	/**
	 * Returns the meta object for enum '{@link cloudmgmt.ScalingDecision <em>Scaling Decision</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Scaling Decision</em>'.
	 * @see cloudmgmt.ScalingDecision
	 * @generated
	 */
	EEnum getScalingDecision();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	CloudResourceManagementFactory getCloudResourceManagementFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link cloudmgmt.impl.ResourceImpl <em>Resource</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.impl.ResourceImpl
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getResource()
		 * @generated
		 */
		EClass RESOURCE = eINSTANCE.getResource();

		/**
		 * The meta object literal for the '<em><b>Resource Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE__RESOURCE_ID = eINSTANCE.getResource_ResourceId();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE__NAME = eINSTANCE.getResource_Name();

		/**
		 * The meta object literal for the '<em><b>State</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE__STATE = eINSTANCE.getResource_State();

		/**
		 * The meta object literal for the '<em><b>Cost Per Hour</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE__COST_PER_HOUR = eINSTANCE.getResource_CostPerHour();

		/**
		 * The meta object literal for the '<em><b>Volumes</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RESOURCE__VOLUMES = eINSTANCE.getResource_Volumes();

		/**
		 * The meta object literal for the '{@link cloudmgmt.impl.ComputeInstanceImpl <em>Compute Instance</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.impl.ComputeInstanceImpl
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getComputeInstance()
		 * @generated
		 */
		EClass COMPUTE_INSTANCE = eINSTANCE.getComputeInstance();

		/**
		 * The meta object literal for the '<em><b>Cpu</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPUTE_INSTANCE__CPU = eINSTANCE.getComputeInstance_Cpu();

		/**
		 * The meta object literal for the '<em><b>Memory</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPUTE_INSTANCE__MEMORY = eINSTANCE.getComputeInstance_Memory();

		/**
		 * The meta object literal for the '<em><b>Os Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPUTE_INSTANCE__OS_TYPE = eINSTANCE.getComputeInstance_OsType();

		/**
		 * The meta object literal for the '{@link cloudmgmt.impl.ContainerImpl <em>Container</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.impl.ContainerImpl
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getContainer()
		 * @generated
		 */
		EClass CONTAINER = eINSTANCE.getContainer();

		/**
		 * The meta object literal for the '<em><b>Image</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONTAINER__IMAGE = eINSTANCE.getContainer_Image();

		/**
		 * The meta object literal for the '<em><b>Port</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONTAINER__PORT = eINSTANCE.getContainer_Port();

		/**
		 * The meta object literal for the '<em><b>Max Memory</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONTAINER__MAX_MEMORY = eINSTANCE.getContainer_MaxMemory();

		/**
		 * The meta object literal for the '{@link cloudmgmt.impl.DatabaseImpl <em>Database</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.impl.DatabaseImpl
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getDatabase()
		 * @generated
		 */
		EClass DATABASE = eINSTANCE.getDatabase();

		/**
		 * The meta object literal for the '<em><b>Engine</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DATABASE__ENGINE = eINSTANCE.getDatabase_Engine();

		/**
		 * The meta object literal for the '<em><b>Storage GB</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DATABASE__STORAGE_GB = eINSTANCE.getDatabase_StorageGB();

		/**
		 * The meta object literal for the '<em><b>Max Connections</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DATABASE__MAX_CONNECTIONS = eINSTANCE.getDatabase_MaxConnections();

		/**
		 * The meta object literal for the '{@link cloudmgmt.impl.ResourcePoolImpl <em>Resource Pool</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.impl.ResourcePoolImpl
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getResourcePool()
		 * @generated
		 */
		EClass RESOURCE_POOL = eINSTANCE.getResourcePool();

		/**
		 * The meta object literal for the '<em><b>Pool Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE_POOL__POOL_ID = eINSTANCE.getResourcePool_PoolId();

		/**
		 * The meta object literal for the '<em><b>Max Resources</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE_POOL__MAX_RESOURCES = eINSTANCE.getResourcePool_MaxResources();

		/**
		 * The meta object literal for the '<em><b>Current Resources</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE_POOL__CURRENT_RESOURCES = eINSTANCE.getResourcePool_CurrentResources();

		/**
		 * The meta object literal for the '<em><b>Budget Limit</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE_POOL__BUDGET_LIMIT = eINSTANCE.getResourcePool_BudgetLimit();

		/**
		 * The meta object literal for the '<em><b>Resources</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RESOURCE_POOL__RESOURCES = eINSTANCE.getResourcePool_Resources();

		/**
		 * The meta object literal for the '{@link cloudmgmt.impl.AutoScalerImpl <em>Auto Scaler</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.impl.AutoScalerImpl
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getAutoScaler()
		 * @generated
		 */
		EClass AUTO_SCALER = eINSTANCE.getAutoScaler();

		/**
		 * The meta object literal for the '<em><b>Min Instances</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AUTO_SCALER__MIN_INSTANCES = eINSTANCE.getAutoScaler_MinInstances();

		/**
		 * The meta object literal for the '<em><b>Max Instances</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AUTO_SCALER__MAX_INSTANCES = eINSTANCE.getAutoScaler_MaxInstances();

		/**
		 * The meta object literal for the '<em><b>Target CPU</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AUTO_SCALER__TARGET_CPU = eINSTANCE.getAutoScaler_TargetCPU();

		/**
		 * The meta object literal for the '<em><b>Current Instances</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AUTO_SCALER__CURRENT_INSTANCES = eINSTANCE.getAutoScaler_CurrentInstances();

		/**
		 * The meta object literal for the '<em><b>Resource Pool</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AUTO_SCALER__RESOURCE_POOL = eINSTANCE.getAutoScaler_ResourcePool();

		/**
		 * The meta object literal for the '{@link cloudmgmt.impl.VolumeImpl <em>Volume</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.impl.VolumeImpl
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getVolume()
		 * @generated
		 */
		EClass VOLUME = eINSTANCE.getVolume();

		/**
		 * The meta object literal for the '<em><b>Volume Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute VOLUME__VOLUME_ID = eINSTANCE.getVolume_VolumeId();

		/**
		 * The meta object literal for the '<em><b>Size</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute VOLUME__SIZE = eINSTANCE.getVolume_Size();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute VOLUME__TYPE = eINSTANCE.getVolume_Type();

		/**
		 * The meta object literal for the '<em><b>Attached To</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute VOLUME__ATTACHED_TO = eINSTANCE.getVolume_AttachedTo();

		/**
		 * The meta object literal for the '{@link cloudmgmt.impl.UserImpl <em>User</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.impl.UserImpl
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getUser()
		 * @generated
		 */
		EClass USER = eINSTANCE.getUser();

		/**
		 * The meta object literal for the '<em><b>User Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute USER__USER_ID = eINSTANCE.getUser_UserId();

		/**
		 * The meta object literal for the '<em><b>Email</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute USER__EMAIL = eINSTANCE.getUser_Email();

		/**
		 * The meta object literal for the '<em><b>Resources</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference USER__RESOURCES = eINSTANCE.getUser_Resources();

		/**
		 * The meta object literal for the '{@link cloudmgmt.impl.ResourceSpecImpl <em>Resource Spec</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.impl.ResourceSpecImpl
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getResourceSpec()
		 * @generated
		 */
		EClass RESOURCE_SPEC = eINSTANCE.getResourceSpec();

		/**
		 * The meta object literal for the '<em><b>Resource Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE_SPEC__RESOURCE_TYPE = eINSTANCE.getResourceSpec_ResourceType();

		/**
		 * The meta object literal for the '<em><b>Cpu</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE_SPEC__CPU = eINSTANCE.getResourceSpec_Cpu();

		/**
		 * The meta object literal for the '<em><b>Memory</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE_SPEC__MEMORY = eINSTANCE.getResourceSpec_Memory();

		/**
		 * The meta object literal for the '<em><b>Storage Size</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE_SPEC__STORAGE_SIZE = eINSTANCE.getResourceSpec_StorageSize();

		/**
		 * The meta object literal for the '{@link cloudmgmt.impl.CostCalculatorImpl <em>Cost Calculator</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.impl.CostCalculatorImpl
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getCostCalculator()
		 * @generated
		 */
		EClass COST_CALCULATOR = eINSTANCE.getCostCalculator();

		/**
		 * The meta object literal for the '{@link cloudmgmt.ResourceState <em>Resource State</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.ResourceState
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getResourceState()
		 * @generated
		 */
		EEnum RESOURCE_STATE = eINSTANCE.getResourceState();

		/**
		 * The meta object literal for the '{@link cloudmgmt.VolumeType <em>Volume Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.VolumeType
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getVolumeType()
		 * @generated
		 */
		EEnum VOLUME_TYPE = eINSTANCE.getVolumeType();

		/**
		 * The meta object literal for the '{@link cloudmgmt.DatabaseEngine <em>Database Engine</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.DatabaseEngine
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getDatabaseEngine()
		 * @generated
		 */
		EEnum DATABASE_ENGINE = eINSTANCE.getDatabaseEngine();

		/**
		 * The meta object literal for the '{@link cloudmgmt.ResourceType <em>Resource Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.ResourceType
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getResourceType()
		 * @generated
		 */
		EEnum RESOURCE_TYPE = eINSTANCE.getResourceType();

		/**
		 * The meta object literal for the '{@link cloudmgmt.ScalingDecision <em>Scaling Decision</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cloudmgmt.ScalingDecision
		 * @see cloudmgmt.impl.CloudResourceManagementPackageImpl#getScalingDecision()
		 * @generated
		 */
		EEnum SCALING_DECISION = eINSTANCE.getScalingDecision();

	}

} //CloudResourceManagementPackage
