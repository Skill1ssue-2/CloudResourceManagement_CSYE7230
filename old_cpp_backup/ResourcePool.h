#ifndef RESOURCEPOOL_H
#define RESOURCEPOOL_H

class ResourcePool {

private:
	string poolId;
	int maxResources;
	int currentResources;
	double budgetLimit;

public:
	Resource allocateResource();

	void releaseResource();

	double getCurrentCost();
};

#endif
