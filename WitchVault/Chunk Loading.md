Describes the processes of loading a chunk, from the PackedByteArray to its visualization on the screen.  Also provides methods for choosing which chunks to load in what detail.


Each chunk gets a MeshInstance and a CollisionObject both of which will have the same shape created by a compute shader calculating the faces that need to be drawn.  These triangles

Doesn't need all 3145728 triangles for each draw call, can decode the position of the vertex using ~ 29 bits: 18 for block position, 8 for material -> color, and 3 for what corner of the block.  That is one float (4-bytes) for each vertex, four for each face.

Maybe find a way to draw a side using one vertex by defining the last three bits to be which side of the block instead of which corner.  Don't know how.