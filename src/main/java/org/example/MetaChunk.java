package org.example;

/*
class_name MetaChunk
extends Node



func inRange(a: Vector3i, b: Vector3i) -> bool:
	var c = abs(b-a)
	return c.x <= 1 and c.y <= 1 and c.z <= 1

func chunkToV(a):
	if a < 0 or a >= mult3: return null
	return Vector3i(int(a/mult2) % mult, int(a/mult) % mult, a % mult)

func _init(k: int, pPos: Vector3, cPos: Vector3i, gBlks: Callable):
	kScale = k
	pos = cPos
	mult = CHUNK_MULTIPLES[kScale]
	mult2 = mult*mult
	mult3 = mult2*mult
	getBlocks = gBlks

	if k > 0 and inRange(pPos/(BLOCK_SCALES[kScale]*Global.DIMENSION[0]), pos):
		subChunks = true
		innerChunks.resize(mult3)
		for i in range(mult3):
			innerChunks[i] = MetaChunk.new(k-1, pPos, chunkToV(i)+pos*mult, getBlocks)
			self.add_child(innerChunks[i])
	else:
		subChunks = false
		c = theChunk.instantiate()
		c._ready()
		c.blocks = getBlocks.call(kScale, pos)
		c.set_chunk_scale(kScale)
		c.set_chunk_position(pos)
		c.build()
		c.update()
		self.add_child(c)

func changeVisibility(v: bool):
	if subChunks:
		for i in innerChunks: i.changeVisibility(v)
	else:
		c.visible = v

func update(k: int, pPos: Vector3):
	if k != kScale and subChunks:
		for i in innerChunks: i.update(k, pPos)
	elif k == kScale:
		if kScale > 0 and inRange(pPos/(BLOCK_SCALES[kScale]*Global.DIMENSION[0]), pos):
			subChunks = true
			if c != null: c.visible = false
			if innerChunks.is_empty():
				innerChunks.resize(mult3)
				for i in range(mult3):
					innerChunks[i] = MetaChunk.new(kScale-1, pPos, chunkToV(i)+pos*mult, getBlocks)
					self.add_child(innerChunks[i])
			else:
				for i in innerChunks: i.update(k-1, pPos)
		else:
			subChunks = false
			if innerChunks != null:
				for i in innerChunks: i.changeVisibility(false)
			if c == null:
				c = theChunk.instantiate()
				c._ready()
				c.blocks = getBlocks.call(kScale, pos)
				c.set_chunk_scale(kScale)
				c.set_chunk_position(pos)
				c.build()
				c.update()
				self.add_child(c)
			else: c.visible = true

 */

import org.joml.Vector3i;
import org.lwjgl.system.Callback;

import java.util.function.Function;

public class MetaChunk {

    float[] testVertices = {};
    int[] testIndices = {};
    static int[] CHUNK_MULTIPLES = {0, 2, 2, 2, 2, 5};
    static float[] BLOCK_SCALES = {0.125f, 0.125f*2, 0.125f*4, 0.125f*8, .125f*16, .125f*16*5};

    MetaChunk[] innerChunks = new MetaChunk[8];
    Chunk c;
    Vector3i pos;
    int kScale;
    boolean subChunks;
    int mult;
    int mult2;
    int mult3;
    Function<Integer, Integer[]> getBlocks;



}
