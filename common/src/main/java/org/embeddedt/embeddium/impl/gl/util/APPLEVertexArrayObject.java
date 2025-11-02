package org.embeddedt.embeddium.impl.gl.util;

import org.lwjgl.opengl.GL;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.NativeType;

import java.nio.IntBuffer;

import static org.lwjgl.system.MemoryStack.stackGet;
import static org.lwjgl.system.MemoryUtil.memAddress;

/**
 * Native bindings to the <a href="https://registry.khronos.org/OpenGL/extensions/APPLE/APPLE_vertex_array_object.txt">APPLE_vertex_array_object</a> extension.
 */
public class APPLEVertexArrayObject {
	private static final long bindVertexArray = GL.getFunctionProvider().getFunctionAddress("glBindVertexArrayAPPLE");
	private static final long deleteVertexArrays = GL.getFunctionProvider().getFunctionAddress("glDeleteVertexArrays");
	private static final long genVertexArrays = GL.getFunctionProvider().getFunctionAddress("glGenVertexArraysAPPLE");
	private static final long isVertexArray = GL.getFunctionProvider().getFunctionAddress("glIsVertexArrayAPPLE");

	public static final boolean supported = bindVertexArray != 0;

	public static void glBindVertexArray(@NativeType("GLuint") int array) {
		JNI.callV(array, bindVertexArray);
	}

	public static void nglDeleteVertexArrays(int n, long arrays) {
		JNI.callPV(n, arrays, deleteVertexArrays);
	}

	public static void glDeleteVertexArrays(@NativeType("GLuint const *") IntBuffer arrays) {
		nglDeleteVertexArrays(arrays.remaining(), memAddress(arrays));
	}

	public static void glDeleteVertexArrays(@NativeType("GLuint const *") int array) {
		MemoryStack stack = stackGet(); int stackPointer = stack.getPointer();
		try {
			IntBuffer arrays = stack.callocInt(1);
			arrays.put(0, array);
			nglDeleteVertexArrays(1, memAddress(arrays));
		} finally {
			stack.setPointer(stackPointer);
		}
	}

	public static void nglGenVertexArrays(int n, long arrays) {
		JNI.callPV(n, arrays, genVertexArrays);
	}

	public static void glGenVertexArrays(@NativeType("GLuint *") IntBuffer arrays) {
		nglGenVertexArrays(arrays.remaining(), memAddress(arrays));
	}

	public static int glGenVertexArrays() {
		MemoryStack stack = stackGet(); int stackPointer = stack.getPointer();
		try {
			IntBuffer arrays = stack.callocInt(1);
			nglGenVertexArrays(1, memAddress(arrays));
			return arrays.get(0);
		} finally {
			stack.setPointer(stackPointer);
		}
	}

	public static boolean glIsVertexArrayAPPLE(@NativeType("GLuint") int array) {
		return JNI.callZ(array, isVertexArray);
	}
}
