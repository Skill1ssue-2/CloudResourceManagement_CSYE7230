#ifndef VOLUME_H
#define VOLUME_H

class Volume {

private:
	string volumeId;
	int size;
	VolumeType type;
	string attachedTo;

public:
	void attach();

	void detach();

	void ready();

	void use();

	void detach_Available();

	void snapshot();

	void createFailed();

	void deleteVolume();
};

#endif
