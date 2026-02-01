## World

void save (Vector3, PackedByteArray)
	schedules chunk data to be saved asynchronously into an image.  To be called by a chunk when it changes to a different scale or if a chunk is of scale 0 when an autosave occurs.
PackedByteArray load (Vector3)
	schedules either loading of a chunk from an image previously unloaded, or generation of a chunk from the [[#Biomes]] class.

## Biomes 
PackedByteArray generateChunk (Vector3)
	 Generates the given chunk.  First checks if the chunk is from the list of presets, if not then it generates it using the chunk's biome.  The chunk may need to be generated from more than one biome

## Biome

constructor (int bSeed, variant bVolume)
	Sets the random number generator's seed to be bSeed and defines the biome's volume to bVolume.  Then calls generateBiome()

void generateBiome ()
	Performs any necessary pre-calculation for custom elements of the biome.  Default definition does nothing.
boolean chunkInBiome (Vector3)
	Returns if any part of the chunk is inside the biome.
PackedByteArray generateChunk (Vector3)
	Generates the given Chunk.  Default definition just returns a chunk of entirely air


## Mesher

constructor()
	initializes the compute shaders into the ComputeManager

Mesh computeMesh (PackedByteArray)
	runs pipeline to make list of custom formatted vertices in a PackedFloat32Array.  Puts the list into index Mesh.Array_Custom0 of ArrayMesh with primitive as Triangle Strip, ... #TODO