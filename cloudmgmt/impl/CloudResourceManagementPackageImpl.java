/**
 */
package cloudmgmt.impl;

import cloudmgmt.AutoScaler;
import cloudmgmt.CloudResourceManagementFactory;
import cloudmgmt.CloudResourceManagementPackage;
import cloudmgmt.ComputeInstance;
import cloudmgmt.CostCalculator;
import cloudmgmt.Database;
import cloudmgmt.DatabaseEngine;
import cloudmgmt.Resource;
import cloudmgmt.ResourcePool;
import cloudmgmt.ResourceSpec;
import cloudmgmt.ResourceState;
import cloudmgmt.ResourceType;
import cloudmgmt.ScalingDecision;
import cloudmgmt.User;
import cloudmgmt.Volume;
import cloudmgmt.VolumeType;

import cloudmgmt.util.CloudResourceManagementValidator;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EValidator;

import org.eclipse.emf.ecore.impl.EPackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class CloudResourceManagementPackageImpl extends EPackageImpl implements CloudResourceManagementPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass resourceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass computeInstanceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass containerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass databaseEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass resourcePoolEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass autoScalerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass volumeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass userEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass resourceSpecEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass costCalculatorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum resourceStateEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum volumeTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum databaseEngineEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum resourceTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum scalingDecisionEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see cloudmgmt.CloudResourceManagementPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private CloudResourceManagementPackageImpl() {
		super(eNS_URI, CloudResourceManagementFactory.eINSTANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link CloudResourceManagementPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static CloudResourceManagementPackage init() {
		if (isInited)
			return (CloudResourceManagementPackage) EPackage.Registry.INSTANCE
					.getEPackage(CloudResourceManagementPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredCloudResourceManagementPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		CloudResourceManagementPackageImpl theCloudResourceManagementPackage = registeredCloudResourceManagementPackage instanceof CloudResourceManagementPackageImpl
				? (CloudResourceManagementPackageImpl) registeredCloudResourceManagementPackage
				: new CloudResourceManagementPackageImpl();

		isInited = true;

		// Create package meta-data objects
		theCloudResourceManagementPackage.createPackageContents();

		// Initialize created meta-data
		theCloudResourceManagementPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put(theCloudResourceManagementPackage, new EValidator.Descriptor() {
			@Override
			public EValidator getEValidator() {
				return CloudResourceManagementValidator.INSTANCE;
			}
		});

		// Mark meta-data to indicate it can't be changed
		theCloudResourceManagementPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(CloudResourceManagementPackage.eNS_URI, theCloudResourceManagementPackage);
		return theCloudResourceManagementPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getResource() {
		return resourceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResource_ResourceId() {
		return (EAttribute) resourceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResource_Name() {
		return (EAttribute) resourceEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResource_State() {
		return (EAttribute) resourceEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResource_CostPerHour() {
		return (EAttribute) resourceEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getResource_Volumes() {
		return (EReference) resourceEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getComputeInstance() {
		return computeInstanceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComputeInstance_Cpu() {
		return (EAttribute) computeInstanceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComputeInstance_Memory() {
		return (EAttribute) computeInstanceEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComputeInstance_OsType() {
		return (EAttribute) computeInstanceEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getContainer() {
		return containerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getContainer_Image() {
		return (EAttribute) containerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getContainer_Port() {
		return (EAttribute) containerEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getContainer_MaxMemory() {
		return (EAttribute) containerEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getDatabase() {
		return databaseEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getDatabase_Engine() {
		return (EAttribute) databaseEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getDatabase_StorageGB() {
		return (EAttribute) databaseEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getDatabase_MaxConnections() {
		return (EAttribute) databaseEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getResourcePool() {
		return resourcePoolEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResourcePool_PoolId() {
		return (EAttribute) resourcePoolEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResourcePool_MaxResources() {
		return (EAttribute) resourcePoolEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResourcePool_CurrentResources() {
		return (EAttribute) resourcePoolEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResourcePool_BudgetLimit() {
		return (EAttribute) resourcePoolEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getResourcePool_Resources() {
		return (EReference) resourcePoolEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getAutoScaler() {
		return autoScalerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAutoScaler_MinInstances() {
		return (EAttribute) autoScalerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAutoScaler_MaxInstances() {
		return (EAttribute) autoScalerEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAutoScaler_TargetCPU() {
		return (EAttribute) autoScalerEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAutoScaler_CurrentInstances() {
		return (EAttribute) autoScalerEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAutoScaler_ResourcePool() {
		return (EReference) autoScalerEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getVolume() {
		return volumeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getVolume_VolumeId() {
		return (EAttribute) volumeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getVolume_Size() {
		return (EAttribute) volumeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getVolume_Type() {
		return (EAttribute) volumeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getVolume_AttachedTo() {
		return (EAttribute) volumeEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getUser() {
		return userEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getUser_UserId() {
		return (EAttribute) userEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getUser_Email() {
		return (EAttribute) userEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getUser_Resources() {
		return (EReference) userEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getResourceSpec() {
		return resourceSpecEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResourceSpec_ResourceType() {
		return (EAttribute) resourceSpecEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResourceSpec_Cpu() {
		return (EAttribute) resourceSpecEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResourceSpec_Memory() {
		return (EAttribute) resourceSpecEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResourceSpec_StorageSize() {
		return (EAttribute) resourceSpecEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCostCalculator() {
		return costCalculatorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getResourceState() {
		return resourceStateEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getVolumeType() {
		return volumeTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getDatabaseEngine() {
		return databaseEngineEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getResourceType() {
		return resourceTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getScalingDecision() {
		return scalingDecisionEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CloudResourceManagementFactory getCloudResourceManagementFactory() {
		return (CloudResourceManagementFactory) getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated)
			return;
		isCreated = true;

		// Create classes and their features
		resourceEClass = createEClass(RESOURCE);
		createEAttribute(resourceEClass, RESOURCE__RESOURCE_ID);
		createEAttribute(resourceEClass, RESOURCE__NAME);
		createEAttribute(resourceEClass, RESOURCE__STATE);
		createEAttribute(resourceEClass, RESOURCE__COST_PER_HOUR);
		createEReference(resourceEClass, RESOURCE__VOLUMES);

		computeInstanceEClass = createEClass(COMPUTE_INSTANCE);
		createEAttribute(computeInstanceEClass, COMPUTE_INSTANCE__CPU);
		createEAttribute(computeInstanceEClass, COMPUTE_INSTANCE__MEMORY);
		createEAttribute(computeInstanceEClass, COMPUTE_INSTANCE__OS_TYPE);

		containerEClass = createEClass(CONTAINER);
		createEAttribute(containerEClass, CONTAINER__IMAGE);
		createEAttribute(containerEClass, CONTAINER__PORT);
		createEAttribute(containerEClass, CONTAINER__MAX_MEMORY);

		databaseEClass = createEClass(DATABASE);
		createEAttribute(databaseEClass, DATABASE__ENGINE);
		createEAttribute(databaseEClass, DATABASE__STORAGE_GB);
		createEAttribute(databaseEClass, DATABASE__MAX_CONNECTIONS);

		resourcePoolEClass = createEClass(RESOURCE_POOL);
		createEAttribute(resourcePoolEClass, RESOURCE_POOL__POOL_ID);
		createEAttribute(resourcePoolEClass, RESOURCE_POOL__MAX_RESOURCES);
		createEAttribute(resourcePoolEClass, RESOURCE_POOL__CURRENT_RESOURCES);
		createEAttribute(resourcePoolEClass, RESOURCE_POOL__BUDGET_LIMIT);
		createEReference(resourcePoolEClass, RESOURCE_POOL__RESOURCES);

		autoScalerEClass = createEClass(AUTO_SCALER);
		createEAttribute(autoScalerEClass, AUTO_SCALER__MIN_INSTANCES);
		createEAttribute(autoScalerEClass, AUTO_SCALER__MAX_INSTANCES);
		createEAttribute(autoScalerEClass, AUTO_SCALER__TARGET_CPU);
		createEAttribute(autoScalerEClass, AUTO_SCALER__CURRENT_INSTANCES);
		createEReference(autoScalerEClass, AUTO_SCALER__RESOURCE_POOL);

		volumeEClass = createEClass(VOLUME);
		createEAttribute(volumeEClass, VOLUME__VOLUME_ID);
		createEAttribute(volumeEClass, VOLUME__SIZE);
		createEAttribute(volumeEClass, VOLUME__TYPE);
		createEAttribute(volumeEClass, VOLUME__ATTACHED_TO);

		userEClass = createEClass(USER);
		createEAttribute(userEClass, USER__USER_ID);
		createEAttribute(userEClass, USER__EMAIL);
		createEReference(userEClass, USER__RESOURCES);

		resourceSpecEClass = createEClass(RESOURCE_SPEC);
		createEAttribute(resourceSpecEClass, RESOURCE_SPEC__RESOURCE_TYPE);
		createEAttribute(resourceSpecEClass, RESOURCE_SPEC__CPU);
		createEAttribute(resourceSpecEClass, RESOURCE_SPEC__MEMORY);
		createEAttribute(resourceSpecEClass, RESOURCE_SPEC__STORAGE_SIZE);

		costCalculatorEClass = createEClass(COST_CALCULATOR);

		// Create enums
		resourceStateEEnum = createEEnum(RESOURCE_STATE);
		volumeTypeEEnum = createEEnum(VOLUME_TYPE);
		databaseEngineEEnum = createEEnum(DATABASE_ENGINE);
		resourceTypeEEnum = createEEnum(RESOURCE_TYPE);
		scalingDecisionEEnum = createEEnum(SCALING_DECISION);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized)
			return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		computeInstanceEClass.getESuperTypes().add(this.getResource());
		containerEClass.getESuperTypes().add(this.getResource());
		databaseEClass.getESuperTypes().add(this.getResource());

		// Initialize classes, features, and operations; add parameters
		initEClass(resourceEClass, Resource.class, "Resource", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getResource_ResourceId(), ecorePackage.getEString(), "resourceId", null, 0, 1, Resource.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getResource_Name(), ecorePackage.getEString(), "name", null, 0, 1, Resource.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getResource_State(), this.getResourceState(), "state", null, 0, 1, Resource.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getResource_CostPerHour(), ecorePackage.getEDouble(), "costPerHour", null, 0, 1, Resource.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getResource_Volumes(), this.getVolume(), null, "volumes", null, 0, -1, Resource.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(computeInstanceEClass, ComputeInstance.class, "ComputeInstance", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getComputeInstance_Cpu(), ecorePackage.getEInt(), "cpu", null, 0, 1, ComputeInstance.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComputeInstance_Memory(), ecorePackage.getEInt(), "memory", null, 0, 1, ComputeInstance.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComputeInstance_OsType(), ecorePackage.getEString(), "osType", null, 0, 1,
				ComputeInstance.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		initEClass(containerEClass, cloudmgmt.Container.class, "Container", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getContainer_Image(), ecorePackage.getEString(), "image", null, 0, 1, cloudmgmt.Container.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getContainer_Port(), ecorePackage.getEInt(), "port", null, 0, 1, cloudmgmt.Container.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getContainer_MaxMemory(), ecorePackage.getEInt(), "maxMemory", null, 0, 1,
				cloudmgmt.Container.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(databaseEClass, Database.class, "Database", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getDatabase_Engine(), this.getDatabaseEngine(), "engine", null, 0, 1, Database.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getDatabase_StorageGB(), ecorePackage.getEInt(), "storageGB", null, 0, 1, Database.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getDatabase_MaxConnections(), ecorePackage.getEInt(), "maxConnections", null, 0, 1,
				Database.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		initEClass(resourcePoolEClass, ResourcePool.class, "ResourcePool", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getResourcePool_PoolId(), ecorePackage.getEString(), "poolId", null, 0, 1, ResourcePool.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getResourcePool_MaxResources(), ecorePackage.getEInt(), "maxResources", null, 0, 1,
				ResourcePool.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getResourcePool_CurrentResources(), ecorePackage.getEInt(), "currentResources", null, 0, 1,
				ResourcePool.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getResourcePool_BudgetLimit(), ecorePackage.getEDouble(), "budgetLimit", null, 0, 1,
				ResourcePool.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getResourcePool_Resources(), this.getResource(), null, "resources", null, 0, -1,
				ResourcePool.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(autoScalerEClass, AutoScaler.class, "AutoScaler", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAutoScaler_MinInstances(), ecorePackage.getEInt(), "minInstances", null, 0, 1,
				AutoScaler.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getAutoScaler_MaxInstances(), ecorePackage.getEInt(), "maxInstances", null, 0, 1,
				AutoScaler.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getAutoScaler_TargetCPU(), ecorePackage.getEInt(), "targetCPU", null, 0, 1, AutoScaler.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAutoScaler_CurrentInstances(), ecorePackage.getEInt(), "currentInstances", null, 0, 1,
				AutoScaler.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getAutoScaler_ResourcePool(), this.getResourcePool(), null, "resourcePool", null, 0, 1,
				AutoScaler.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(volumeEClass, Volume.class, "Volume", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getVolume_VolumeId(), ecorePackage.getEString(), "volumeId", null, 0, 1, Volume.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getVolume_Size(), ecorePackage.getEInt(), "size", null, 0, 1, Volume.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getVolume_Type(), this.getVolumeType(), "type", null, 0, 1, Volume.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getVolume_AttachedTo(), ecorePackage.getEString(), "attachedTo", null, 0, 1, Volume.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(userEClass, User.class, "User", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getUser_UserId(), ecorePackage.getEString(), "userId", null, 0, 1, User.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getUser_Email(), ecorePackage.getEString(), "email", null, 0, 1, User.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getUser_Resources(), this.getResource(), null, "resources", null, 0, -1, User.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(resourceSpecEClass, ResourceSpec.class, "ResourceSpec", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getResourceSpec_ResourceType(), this.getResourceType(), "resourceType", null, 0, 1,
				ResourceSpec.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getResourceSpec_Cpu(), ecorePackage.getEInt(), "cpu", null, 0, 1, ResourceSpec.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getResourceSpec_Memory(), ecorePackage.getEInt(), "memory", null, 0, 1, ResourceSpec.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getResourceSpec_StorageSize(), ecorePackage.getEInt(), "storageSize", null, 0, 1,
				ResourceSpec.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		initEClass(costCalculatorEClass, CostCalculator.class, "CostCalculator", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		// Initialize enums and add enum literals
		initEEnum(resourceStateEEnum, ResourceState.class, "ResourceState");
		addEEnumLiteral(resourceStateEEnum, ResourceState.PENDING);
		addEEnumLiteral(resourceStateEEnum, ResourceState.RUNNING);
		addEEnumLiteral(resourceStateEEnum, ResourceState.STOPPED);
		addEEnumLiteral(resourceStateEEnum, ResourceState.TERMINATED);

		initEEnum(volumeTypeEEnum, VolumeType.class, "VolumeType");
		addEEnumLiteral(volumeTypeEEnum, VolumeType.SSD);
		addEEnumLiteral(volumeTypeEEnum, VolumeType.HDD);

		initEEnum(databaseEngineEEnum, DatabaseEngine.class, "DatabaseEngine");
		addEEnumLiteral(databaseEngineEEnum, DatabaseEngine.MYSQL);
		addEEnumLiteral(databaseEngineEEnum, DatabaseEngine.POSTGRES);
		addEEnumLiteral(databaseEngineEEnum, DatabaseEngine.MONGODB);

		initEEnum(resourceTypeEEnum, ResourceType.class, "ResourceType");
		addEEnumLiteral(resourceTypeEEnum, ResourceType.COMPUTE_INSTANCE);
		addEEnumLiteral(resourceTypeEEnum, ResourceType.CONTAINER);
		addEEnumLiteral(resourceTypeEEnum, ResourceType.DATABASE);

		initEEnum(scalingDecisionEEnum, ScalingDecision.class, "ScalingDecision");
		addEEnumLiteral(scalingDecisionEEnum, ScalingDecision.SCALE_UP);
		addEEnumLiteral(scalingDecisionEEnum, ScalingDecision.SCALE_DOWN);
		addEEnumLiteral(scalingDecisionEEnum, ScalingDecision.NO_ACTION);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/Ecore
		createEcoreAnnotations();
		// http://www.eclipse.org/emf/2002/Ecore/OCL
		createOCLAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";
		addAnnotation(resourceEClass, source, new String[] { "constraints",
				"validCostPerHour stateNotNull validResourceId uniqueResourceId maxVolumes" });
		addAnnotation(computeInstanceEClass, source,
				new String[] { "constraints", "validCPU validMemory runningRequiresResources terminatedNoVolumes" });
		addAnnotation(containerEClass, source, new String[] { "constraints", "validPort validMaxMemory validImage" });
		addAnnotation(databaseEClass, source,
				new String[] { "constraints", "validStorage validConnections engineNotNull" });
		addAnnotation(resourcePoolEClass, source,
				new String[] { "constraints", "resourceLimit nonNegativeResources budgetPositive resourceCountMatch" });
		addAnnotation(autoScalerEClass, source,
				new String[] { "constraints", "validBounds maxInstanceLimit validTargetCPU hasResourcePool" });
		addAnnotation(volumeEClass, source, new String[] { "constraints", "validSize typeNotNull uniqueVolumeId" });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createOCLAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL";
		addAnnotation(resourceEClass, source,
				new String[] { "validCostPerHour", "self.costPerHour >= 0.0", "stateNotNull", "self.state <> null",
						"validResourceId", "self.resourceId <> null and self.resourceId.size() > 0", "uniqueResourceId",
						"Resource.allInstances()->forAll(r | r <> self implies r.resourceId <> self.resourceId)",
						"maxVolumes", "self.volumes->size() <= 8" });
		addAnnotation(computeInstanceEClass, source, new String[] { "validCPU", "self.cpu >= 1 and self.cpu <= 96",
				"validMemory", "self.memory >= 512 and self.memory mod 512 = 0", "runningRequiresResources",
				"self.state = ResourceState::RUNNING implies (self.cpu > 0 and self.memory > 0)", "terminatedNoVolumes",
				"self.state = ResourceState::TERMINATED implies self.volumes->isEmpty()" });
		addAnnotation(containerEClass, source,
				new String[] { "validPort", "self.port >= 1 and self.port <= 65535", "validMaxMemory",
						"self.maxMemory >= 128 and self.maxMemory <= 8192", "validImage",
						"self.image <> null and self.image.size() > 0" });
		addAnnotation(databaseEClass, source,
				new String[] { "validStorage", "self.storageGB >= 10 and self.storageGB <= 10000", "validConnections",
						"self.maxConnections >= 1 and self.maxConnections <= 1000", "engineNotNull",
						"self.engine <> null" });
		addAnnotation(resourcePoolEClass, source,
				new String[] { "resourceLimit", "self.currentResources <= self.maxResources", "nonNegativeResources",
						"self.currentResources >= 0", "budgetPositive", "self.budgetLimit > 0", "resourceCountMatch",
						"self.currentResources = self.resources->size()" });
		addAnnotation(autoScalerEClass, source,
				new String[] { "validBounds", "self.minInstances >= 1 and self.minInstances <= self.maxInstances",
						"maxInstanceLimit", "self.maxInstances <= 100", "validTargetCPU",
						"self.targetCPU >= 10 and self.targetCPU <= 90", "hasResourcePool",
						"self.resourcePool <> null" });
		addAnnotation(volumeEClass, source,
				new String[] { "validSize", "self.size >= 1 and self.size <= 10240", "typeNotNull", "self.type <> null",
						"uniqueVolumeId",
						"Volume.allInstances()->forAll(v | v <> self implies v.volumeId <> self.volumeId)" });
	}

} //CloudResourceManagementPackageImpl
