package org.embeddedt.embeddium.impl.gl.tessellation;

import org.embeddedt.embeddium.impl.gl.attribute.GlVertexAttributeBinding;
import org.embeddedt.embeddium.impl.gl.device.CommandList;
import org.lwjgl.opengl.EXTGPUShader4;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL20C;
import org.lwjgl.opengl.GL30C;
import org.lwjgl.opengl.GLCapabilities;

public abstract class GlAbstractTessellation implements GlTessellation {
    protected final TessellationBinding[] bindings;

    protected GlAbstractTessellation(TessellationBinding[] bindings) {
        this.bindings = bindings;
    }

    protected void bindAttributes(CommandList commandList) {
        for (TessellationBinding binding : this.bindings) {
            commandList.bindBuffer(binding.target(), binding.buffer());

            for (GlVertexAttributeBinding attrib : binding.attributeBindings()) {
                int index = attrib.getIndex();
                int size = attrib.getCount();
                int type = attrib.getFormat().typeId();
                int stride = attrib.getStride();
                long pointer = attrib.getPointer();

                if (attrib.isIntType()) {
					GLCapabilities caps = GL.getCapabilities();

                    if (caps.OpenGL30) {
                        GL30C.glVertexAttribIPointer(index, size, type, stride, pointer);
                    } else if (caps.GL_EXT_gpu_shader4) {
                        EXTGPUShader4.glVertexAttribIPointerEXT(index, size, type, stride, pointer);
                    } else {
                        GL20C.glVertexAttribPointer(index, size, type, false, stride, pointer);
                    }
                } else {
                    GL20C.glVertexAttribPointer(index, size, type, attrib.isNormalized(), stride, pointer);
                }
                GL20C.glEnableVertexAttribArray(index);
            }
        }
    }
}
