#ifndef AUTOSCALER_H
#define AUTOSCALER_H

class AutoScaler {

private:
	int minInstances;
	int maxInstances;
	int targetCPU;
	int currentInstances;

public:
	ScalingDecision evaluationMetrics();

	void scaleUp();

	void scaleDown();
};

#endif
