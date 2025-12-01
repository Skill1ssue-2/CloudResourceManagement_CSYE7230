#ifndef CONTAINER_H
#define CONTAINER_H

class Container : Resource {

private:
	string image;
	int port;
	int maxMemory;

public:
	void restart();

	void updateImage();

	void imageReady();

	void created();

	void pause();

	void resume();

	void stop();

	void restart_Running();

	void remove();

	void remove_Removed();
};

#endif
