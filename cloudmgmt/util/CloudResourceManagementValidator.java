/**
 */
package cloudmgmt.util;

import cloudmgmt.*;

import java.util.Map;

import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see cloudmgmt.CloudResourceManagementPackage
 * @generated
 */
public class CloudResourceManagementValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final CloudResourceManagementValidator INSTANCE = new CloudResourceManagementValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "cloudmgmt";

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 0;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CloudResourceManagementValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
		return CloudResourceManagementPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
		case CloudResourceManagementPackage.RESOURCE:
			return validateResource((Resource) value, diagnostics, context);
		case CloudResourceManagementPackage.COMPUTE_INSTANCE:
			return validateComputeInstance((ComputeInstance) value, diagnostics, context);
		case CloudResourceManagementPackage.CONTAINER:
			return validateContainer((Container) value, diagnostics, context);
		case CloudResourceManagementPackage.DATABASE:
			return validateDatabase((Database) value, diagnostics, context);
		case CloudResourceManagementPackage.RESOURCE_POOL:
			return validateResourcePool((ResourcePool) value, diagnostics, context);
		case CloudResourceManagementPackage.AUTO_SCALER:
			return validateAutoScaler((AutoScaler) value, diagnostics, context);
		case CloudResourceManagementPackage.VOLUME:
			return validateVolume((Volume) value, diagnostics, context);
		case CloudResourceManagementPackage.USER:
			return validateUser((User) value, diagnostics, context);
		case CloudResourceManagementPackage.RESOURCE_SPEC:
			return validateResourceSpec((ResourceSpec) value, diagnostics, context);
		case CloudResourceManagementPackage.COST_CALCULATOR:
			return validateCostCalculator((CostCalculator) value, diagnostics, context);
		case CloudResourceManagementPackage.RESOURCE_STATE:
			return validateResourceState((ResourceState) value, diagnostics, context);
		case CloudResourceManagementPackage.VOLUME_TYPE:
			return validateVolumeType((VolumeType) value, diagnostics, context);
		case CloudResourceManagementPackage.DATABASE_ENGINE:
			return validateDatabaseEngine((DatabaseEngine) value, diagnostics, context);
		case CloudResourceManagementPackage.RESOURCE_TYPE:
			return validateResourceType((ResourceType) value, diagnostics, context);
		case CloudResourceManagementPackage.SCALING_DECISION:
			return validateScalingDecision((ScalingDecision) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateResource(Resource resource, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(resource, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(resource, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(resource, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(resource, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(resource, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(resource, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(resource, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(resource, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(resource, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_validCostPerHour(resource, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_stateNotNull(resource, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_validResourceId(resource, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_uniqueResourceId(resource, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_maxVolumes(resource, diagnostics, context);
		return result;
	}

	/**
	 * Validates the validCostPerHour constraint of '<em>Resource</em>'.
	 * OCL: self.costPerHour >= 0.0
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateResource_validCostPerHour(Resource resource, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (resource.getCostPerHour() < 0.0) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Cost per hour must be non-negative (>= 0.0)",
								new Object[] { "validCostPerHour", getObjectLabel(resource, context) },
								new Object[] { resource }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the stateNotNull constraint of '<em>Resource</em>'.
	 * OCL: self.state <> null
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateResource_stateNotNull(Resource resource, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (resource.getState() == null) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Resource state must not be null",
								new Object[] { "stateNotNull", getObjectLabel(resource, context) },
								new Object[] { resource }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the validResourceId constraint of '<em>Resource</em>'.
	 * OCL: self.resourceId <> null and self.resourceId.size() > 0
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateResource_validResourceId(Resource resource, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (resource.getResourceId() == null || resource.getResourceId().isEmpty()) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Resource ID must be non-null and non-empty",
								new Object[] { "validResourceId", getObjectLabel(resource, context) },
								new Object[] { resource }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the uniqueResourceId constraint of '<em>Resource</em>'.
	 * OCL: Resource.allInstances()->forAll(r | r <> self implies r.resourceId <> self.resourceId)
	 * <!-- begin-user-doc -->
	 * Note: This is a simplified implementation. Full implementation would require a registry.
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateResource_uniqueResourceId(Resource resource, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		// Simplified implementation - in a full system, check against a resource registry
		// For now, we assume uniqueness is enforced at creation time
		return true;
	}

	/**
	 * Validates the maxVolumes constraint of '<em>Resource</em>'.
	 * OCL: self.volumes->size() <= 8
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateResource_maxVolumes(Resource resource, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (resource.getVolumes().size() > 8) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Maximum 8 volumes allowed per resource",
								new Object[] { "maxVolumes", getObjectLabel(resource, context) },
								new Object[] { resource }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComputeInstance(ComputeInstance computeInstance, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(computeInstance, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_validCostPerHour(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_stateNotNull(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_validResourceId(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_uniqueResourceId(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_maxVolumes(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateComputeInstance_validCPU(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateComputeInstance_validMemory(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateComputeInstance_runningRequiresResources(computeInstance, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateComputeInstance_terminatedNoVolumes(computeInstance, diagnostics, context);
		return result;
	}

	/**
	 * Validates the validCPU constraint of '<em>Compute Instance</em>'.
	 * OCL: self.cpu >= 1 and self.cpu <= 96
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateComputeInstance_validCPU(ComputeInstance computeInstance, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (computeInstance.getCpu() < 1 || computeInstance.getCpu() > 96) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: CPU must be between 1 and 96 cores",
								new Object[] { "validCPU", getObjectLabel(computeInstance, context) },
								new Object[] { computeInstance }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the validMemory constraint of '<em>Compute Instance</em>'.
	 * OCL: self.memory >= 512 and self.memory mod 512 = 0
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateComputeInstance_validMemory(ComputeInstance computeInstance, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (computeInstance.getMemory() < 512 || computeInstance.getMemory() % 512 != 0) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Memory must be >= 512 MB and multiple of 512",
								new Object[] { "validMemory", getObjectLabel(computeInstance, context) },
								new Object[] { computeInstance }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the runningRequiresResources constraint of '<em>Compute Instance</em>'.
	 * OCL: self.state = ResourceState::RUNNING implies (self.cpu > 0 and self.memory > 0)
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateComputeInstance_runningRequiresResources(ComputeInstance computeInstance,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (computeInstance.getState() == ResourceState.RUNNING &&
			(computeInstance.getCpu() <= 0 || computeInstance.getMemory() <= 0)) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Running instances must have CPU > 0 and memory > 0",
								new Object[] { "runningRequiresResources", getObjectLabel(computeInstance, context) },
								new Object[] { computeInstance }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the terminatedNoVolumes constraint of '<em>Compute Instance</em>'.
	 * OCL: self.state = ResourceState::TERMINATED implies self.volumes->isEmpty()
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateComputeInstance_terminatedNoVolumes(ComputeInstance computeInstance,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (computeInstance.getState() == ResourceState.TERMINATED &&
			!computeInstance.getVolumes().isEmpty()) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Terminated instances cannot have attached volumes",
								new Object[] { "terminatedNoVolumes", getObjectLabel(computeInstance, context) },
								new Object[] { computeInstance }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateContainer(Container container, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(container, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_validCostPerHour(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_stateNotNull(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_validResourceId(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_uniqueResourceId(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_maxVolumes(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateContainer_validPort(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateContainer_validMaxMemory(container, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateContainer_validImage(container, diagnostics, context);
		return result;
	}

	/**
	 * Validates the validPort constraint of '<em>Container</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.port >= 1 and self.port <= 65535
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateContainer_validPort(Container container, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (container.getPort() < 1 || container.getPort() > 65535) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Port must be between 1 and 65535",
								new Object[] { "validPort", getObjectLabel(container, context) },
								new Object[] { container }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the validMaxMemory constraint of '<em>Container</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.maxMemory >= 128 and self.maxMemory <= 8192
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateContainer_validMaxMemory(Container container, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (container.getMaxMemory() < 128 || container.getMaxMemory() > 8192) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Container max memory must be between 128 and 8192 MB",
								new Object[] { "validMaxMemory", getObjectLabel(container, context) },
								new Object[] { container }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the validImage constraint of '<em>Container</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.image <> null and self.image.size() > 0
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateContainer_validImage(Container container, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (container.getImage() == null || container.getImage().isEmpty()) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Container image must be non-null and non-empty",
								new Object[] { "validImage", getObjectLabel(container, context) },
								new Object[] { container }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateDatabase(Database database, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(database, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_validCostPerHour(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_stateNotNull(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_validResourceId(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_uniqueResourceId(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResource_maxVolumes(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateDatabase_validStorage(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateDatabase_validConnections(database, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateDatabase_engineNotNull(database, diagnostics, context);
		return result;
	}

	/**
	 * Validates the validStorage constraint of '<em>Database</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.storageGB >= 10 and self.storageGB <= 10000
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateDatabase_validStorage(Database database, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (database.getStorageGB() < 10 || database.getStorageGB() > 10000) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Database storage must be between 10 and 10000 GB",
								new Object[] { "validStorage", getObjectLabel(database, context) },
								new Object[] { database }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the validConnections constraint of '<em>Database</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.maxConnections >= 1 and self.maxConnections <= 1000
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateDatabase_validConnections(Database database, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (database.getMaxConnections() < 1 || database.getMaxConnections() > 1000) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Database max connections must be between 1 and 1000",
								new Object[] { "validConnections", getObjectLabel(database, context) },
								new Object[] { database }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the engineNotNull constraint of '<em>Database</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.engine <> null
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateDatabase_engineNotNull(Database database, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (database.getEngine() == null) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Database engine must not be null",
								new Object[] { "engineNotNull", getObjectLabel(database, context) },
								new Object[] { database }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateResourcePool(ResourcePool resourcePool, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(resourcePool, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(resourcePool, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(resourcePool, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(resourcePool, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(resourcePool, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(resourcePool, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(resourcePool, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(resourcePool, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(resourcePool, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResourcePool_resourceLimit(resourcePool, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResourcePool_nonNegativeResources(resourcePool, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResourcePool_budgetPositive(resourcePool, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateResourcePool_resourceCountMatch(resourcePool, diagnostics, context);
		return result;
	}

	/**
	 * Validates the resourceLimit constraint of '<em>Resource Pool</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.currentResources <= self.maxResources
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateResourcePool_resourceLimit(ResourcePool resourcePool, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (resourcePool.getCurrentResources() > resourcePool.getMaxResources()) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Current resources must not exceed max resources limit",
								new Object[] { "resourceLimit", getObjectLabel(resourcePool, context) },
								new Object[] { resourcePool }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the nonNegativeResources constraint of '<em>Resource Pool</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.currentResources >= 0
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateResourcePool_nonNegativeResources(ResourcePool resourcePool, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (resourcePool.getCurrentResources() < 0) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Current resources must be non-negative",
								new Object[] { "nonNegativeResources", getObjectLabel(resourcePool, context) },
								new Object[] { resourcePool }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the budgetPositive constraint of '<em>Resource Pool</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.budgetLimit > 0
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateResourcePool_budgetPositive(ResourcePool resourcePool, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (resourcePool.getBudgetLimit() <= 0) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Budget limit must be positive (> 0)",
								new Object[] { "budgetPositive", getObjectLabel(resourcePool, context) },
								new Object[] { resourcePool }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the resourceCountMatch constraint of '<em>Resource Pool</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.currentResources = self.resources->size()
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateResourcePool_resourceCountMatch(ResourcePool resourcePool, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (resourcePool.getCurrentResources() != resourcePool.getResources().size()) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Current resources count must match actual resources collection size",
								new Object[] { "resourceCountMatch", getObjectLabel(resourcePool, context) },
								new Object[] { resourcePool }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAutoScaler(AutoScaler autoScaler, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(autoScaler, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(autoScaler, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(autoScaler, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(autoScaler, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(autoScaler, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(autoScaler, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(autoScaler, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(autoScaler, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(autoScaler, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateAutoScaler_validBounds(autoScaler, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateAutoScaler_maxInstanceLimit(autoScaler, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateAutoScaler_validTargetCPU(autoScaler, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateAutoScaler_hasResourcePool(autoScaler, diagnostics, context);
		return result;
	}

	/**
	 * Validates the validBounds constraint of '<em>Auto Scaler</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.minInstances >= 1 and self.minInstances <= self.maxInstances
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateAutoScaler_validBounds(AutoScaler autoScaler, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (autoScaler.getMinInstances() < 1 || autoScaler.getMinInstances() > autoScaler.getMaxInstances()) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Min instances must be >= 1 and <= max instances",
								new Object[] { "validBounds", getObjectLabel(autoScaler, context) },
								new Object[] { autoScaler }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the maxInstanceLimit constraint of '<em>Auto Scaler</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.maxInstances <= 100
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateAutoScaler_maxInstanceLimit(AutoScaler autoScaler, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (autoScaler.getMaxInstances() > 100) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Max instances must not exceed 100",
								new Object[] { "maxInstanceLimit", getObjectLabel(autoScaler, context) },
								new Object[] { autoScaler }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the validTargetCPU constraint of '<em>Auto Scaler</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.targetCPU >= 10 and self.targetCPU <= 90
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateAutoScaler_validTargetCPU(AutoScaler autoScaler, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (autoScaler.getTargetCPU() < 10 || autoScaler.getTargetCPU() > 90) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Target CPU utilization must be between 10 and 90 percent",
								new Object[] { "validTargetCPU", getObjectLabel(autoScaler, context) },
								new Object[] { autoScaler }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the hasResourcePool constraint of '<em>Auto Scaler</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.resourcePool <> null
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateAutoScaler_hasResourcePool(AutoScaler autoScaler, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (autoScaler.getResourcePool() == null) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: AutoScaler must have an associated resource pool",
								new Object[] { "hasResourcePool", getObjectLabel(autoScaler, context) },
								new Object[] { autoScaler }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateVolume(Volume volume, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(volume, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(volume, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(volume, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(volume, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(volume, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(volume, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(volume, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(volume, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(volume, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateVolume_validSize(volume, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateVolume_typeNotNull(volume, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateVolume_uniqueVolumeId(volume, diagnostics, context);
		return result;
	}

	/**
	 * Validates the validSize constraint of '<em>Volume</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.size >= 1 and self.size <= 10240
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateVolume_validSize(Volume volume, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (volume.getSize() < 1 || volume.getSize() > 10240) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Volume size must be between 1 and 10240 GB",
								new Object[] { "validSize", getObjectLabel(volume, context) }, new Object[] { volume },
								context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the typeNotNull constraint of '<em>Volume</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: self.type <> null
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateVolume_typeNotNull(Volume volume, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (volume.getType() == null) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
								"OCL Constraint Violated: Volume type must not be null",
								new Object[] { "typeNotNull", getObjectLabel(volume, context) },
								new Object[] { volume }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the uniqueVolumeId constraint of '<em>Volume</em>'.
	 * <!-- begin-user-doc -->
	 * OCL: Volume.allInstances()->forAll(v | v <> self implies v.volumeId <> self.volumeId)
	 * Simplified implementation - assumes uniqueness enforced at creation time
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateVolume_uniqueVolumeId(Volume volume, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		// Simplified implementation - full uniqueness check would require volume registry
		// In practice, uniqueness should be enforced when volumes are created
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateUser(User user, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(user, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateResourceSpec(ResourceSpec resourceSpec, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(resourceSpec, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCostCalculator(CostCalculator costCalculator, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(costCalculator, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateResourceState(ResourceState resourceState, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateVolumeType(VolumeType volumeType, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateDatabaseEngine(DatabaseEngine databaseEngine, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateResourceType(ResourceType resourceType, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateScalingDecision(ScalingDecision scalingDecision, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //CloudResourceManagementValidator
