#ifndef RESOURCE_H
#define RESOURCE_H

class Resource {

private:
	string resourceId;
	string name;
	int state;
	double costPerHour;
	string createdAt;

public:
	void start();

	void stop();

	void terminate();

	double calculateCost();
};

#endif
