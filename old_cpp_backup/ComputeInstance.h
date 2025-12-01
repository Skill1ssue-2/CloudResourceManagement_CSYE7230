#ifndef COMPUTEINSTANCE_H
#define COMPUTEINSTANCE_H

class ComputeInstance : Resource {

private:
	int cpu;
	int memory;
	string osType;

public:
	void resize();

	void reboot();

	void provision();

	void stop();

	void start();

	void terminate();

	void forceTerminate();
};

#endif
