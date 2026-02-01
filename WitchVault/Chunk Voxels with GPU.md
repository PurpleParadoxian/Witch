(Also implementing Greedy Meshing)

Tests:
- [x] Does shader let you have booleans in a structure output to uint64
- [x] Figure out atomic counters


Pipeline:
1. (64^3) voxel material cube to 64^2 binary numbers for each xyz directions for each face if face is not transparent and in contact with non opaque material.  
	* [[Materials#material_info|material_info]]\[256\] material info static buffer
	* uint_8\[64^3\] input data buffer
	* uint_64\[3\*2\*64\*64\] output binary face buffer
2. (65\*3) greedy mesh each slice with material matching into faces ([[#compute_face_struct]]) up to some maximum number of faces that are allocated using an atomic incrementer 
	* uint_32 atomic counter buffer
	* uint_8\[64^3\] input data buffer
	* uint_64\[3\*2\*64\*64\] input binary face buffer
	* [[#compute_face_struct]]\[64^2\] output faces buffer
3. (64^2) convert any [[#compute_face_struct]]s into four point ccw fans in the correct format, fitting into 32bits/vertex. 
	* [[#compute_face_struct]]\[64^2\] input faces buffer
	* [[#vShader_custom_data_struct]]\[4\*64^2\] output vShader data buffer

### compute_face_struct

```c#
struct compute_face {
	public byte width;
	public byte height;
	public byte offX;
	public byte offY;
	public byte offZ;
	public byte none;
}
//width  = 0-2: material0, 2-8: width
//height = 0-2: material1, 2-8: height
//offX   = 0-2: material2, 2-8: X Offset
//offY   = 0-2: material3, 2-8: Y Offset
//offZ   = 0-1: normalPos, 1-2: collision, 2-8: Z Offset
//none   = 0-2: faceDir
```

Bit packing two bits of the material into each of the first four bytes as the size and offset only need 6 to reach 64.  There is an issue with the offset of whichever direction the face is facing, it needs 65 values, to solve this, if that offset is 0 then the normalPos will determine whether it is 65 or 0 as those positions can each only be facing one direction.


### vShader_custom_data_struct

```c#
struct vector_shader_custom_data {
	public byte X;
	public byte Y;
	public byte Z;
	public byte D;
}
//X = 0-2: material0, 2-8: X
//Y = 0-2: material1, 2-8: Y
//Z = 0-2: material2, 2-8: Z
//D = 0-2: material3, 3-6: corner, 6-7: collision
```