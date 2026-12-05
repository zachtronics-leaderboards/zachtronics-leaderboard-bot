/*
 * Copyright (c) 2026
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.faendir.zachtronics.bot.ms.validation;

import com.faendir.zachtronics.bot.validation.JextractShared;
import com.faendir.zachtronics.bot.validation.NativeLoader;

import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;

/**
 * molek-simlatz FFM wrapper, regenerate if it changes its public API via:
 * * download jextract from <a href="https://jdk.java.net/jextract/">here</a>
 * * run `./jextract molek-simlatz/moleksimlatz.h --header-class-name MolekSimlatzWrapper`
 * * replace the default `SYMBOL_LOOKUP` with `NativeLoader.loadLibrary("moleksimlatz", LIBRARY_ARENA);`
 * * remove the unused downcall tracer (optional)
 * * add `@SuppressWarnings("unused")` (optional)
 */
@SuppressWarnings("ALL")
public class MolekSimlatzWrapper extends JextractShared {

    MolekSimlatzWrapper() {
        // Should not be called directly
    }

    static final Arena LIBRARY_ARENA = Arena.ofAuto();
    static final SymbolLookup SYMBOL_LOOKUP = NativeLoader.loadLibrary("moleksimlatz", LIBRARY_ARENA);

    private static class moleksimlatz_create {
        public static final FunctionDescriptor DESC = FunctionDescriptor.of(
            MolekSimlatzWrapper.C_POINTER,
            MolekSimlatzWrapper.C_POINTER,
            MolekSimlatzWrapper.C_LONG
        );

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("moleksimlatz_create");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * moleksimlatz *moleksimlatz_create(const char *solution, size_t length)
     * }
     */
    public static FunctionDescriptor moleksimlatz_create$descriptor() {
        return moleksimlatz_create.DESC;
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * moleksimlatz *moleksimlatz_create(const char *solution, size_t length)
     * }
     */
    public static MethodHandle moleksimlatz_create$handle() {
        return moleksimlatz_create.HANDLE;
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * moleksimlatz *moleksimlatz_create(const char *solution, size_t length)
     * }
     */
    public static MemorySegment moleksimlatz_create$address() {
        return moleksimlatz_create.ADDR;
    }

    /**
     * {@snippet lang=c :
     * moleksimlatz *moleksimlatz_create(const char *solution, size_t length)
     * }
     */
    public static MemorySegment moleksimlatz_create(MemorySegment solution, long length) {
        var mh$ = moleksimlatz_create.HANDLE;
        try {
            return (MemorySegment)mh$.invokeExact(solution, length);
        } catch (Error | RuntimeException ex) {
            throw ex;
        } catch (Throwable ex$) {
            throw new AssertionError("should not reach here", ex$);
        }
    }

    private static class moleksimlatz_destroy {
        public static final FunctionDescriptor DESC = FunctionDescriptor.ofVoid(
            MolekSimlatzWrapper.C_POINTER
        );

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("moleksimlatz_destroy");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * void moleksimlatz_destroy(moleksimlatz *sim)
     * }
     */
    public static FunctionDescriptor moleksimlatz_destroy$descriptor() {
        return moleksimlatz_destroy.DESC;
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * void moleksimlatz_destroy(moleksimlatz *sim)
     * }
     */
    public static MethodHandle moleksimlatz_destroy$handle() {
        return moleksimlatz_destroy.HANDLE;
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * void moleksimlatz_destroy(moleksimlatz *sim)
     * }
     */
    public static MemorySegment moleksimlatz_destroy$address() {
        return moleksimlatz_destroy.ADDR;
    }

    /**
     * {@snippet lang=c :
     * void moleksimlatz_destroy(moleksimlatz *sim)
     * }
     */
    public static void moleksimlatz_destroy(MemorySegment sim) {
        var mh$ = moleksimlatz_destroy.HANDLE;
        try {
            mh$.invokeExact(sim);
        } catch (Error | RuntimeException ex) {
            throw ex;
        } catch (Throwable ex$) {
            throw new AssertionError("should not reach here", ex$);
        }
    }

    private static class moleksimlatz_simulate {
        public static final FunctionDescriptor DESC = FunctionDescriptor.of(
            MolekSimlatzWrapper.C_BOOL,
            MolekSimlatzWrapper.C_POINTER,
            MolekSimlatzWrapper.C_INT
        );

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("moleksimlatz_simulate");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * bool moleksimlatz_simulate(moleksimlatz *sim, uint32_t cycle_limit)
     * }
     */
    public static FunctionDescriptor moleksimlatz_simulate$descriptor() {
        return moleksimlatz_simulate.DESC;
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * bool moleksimlatz_simulate(moleksimlatz *sim, uint32_t cycle_limit)
     * }
     */
    public static MethodHandle moleksimlatz_simulate$handle() {
        return moleksimlatz_simulate.HANDLE;
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * bool moleksimlatz_simulate(moleksimlatz *sim, uint32_t cycle_limit)
     * }
     */
    public static MemorySegment moleksimlatz_simulate$address() {
        return moleksimlatz_simulate.ADDR;
    }

    /**
     * {@snippet lang=c :
     * bool moleksimlatz_simulate(moleksimlatz *sim, uint32_t cycle_limit)
     * }
     */
    public static boolean moleksimlatz_simulate(MemorySegment sim, int cycle_limit) {
        var mh$ = moleksimlatz_simulate.HANDLE;
        try {
            return (boolean)mh$.invokeExact(sim, cycle_limit);
        } catch (Error | RuntimeException ex) {
            throw ex;
        } catch (Throwable ex$) {
            throw new AssertionError("should not reach here", ex$);
        }
    }

    private static class moleksimlatz_get_puzzle_id {
        public static final FunctionDescriptor DESC = FunctionDescriptor.of(
            MolekSimlatzWrapper.C_CHAR,
            MolekSimlatzWrapper.C_POINTER
        );

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("moleksimlatz_get_puzzle_id");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * uint8_t moleksimlatz_get_puzzle_id(const moleksimlatz *sim)
     * }
     */
    public static FunctionDescriptor moleksimlatz_get_puzzle_id$descriptor() {
        return moleksimlatz_get_puzzle_id.DESC;
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * uint8_t moleksimlatz_get_puzzle_id(const moleksimlatz *sim)
     * }
     */
    public static MethodHandle moleksimlatz_get_puzzle_id$handle() {
        return moleksimlatz_get_puzzle_id.HANDLE;
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * uint8_t moleksimlatz_get_puzzle_id(const moleksimlatz *sim)
     * }
     */
    public static MemorySegment moleksimlatz_get_puzzle_id$address() {
        return moleksimlatz_get_puzzle_id.ADDR;
    }

    /**
     * {@snippet lang=c :
     * uint8_t moleksimlatz_get_puzzle_id(const moleksimlatz *sim)
     * }
     */
    public static byte moleksimlatz_get_puzzle_id(MemorySegment sim) {
        var mh$ = moleksimlatz_get_puzzle_id.HANDLE;
        try {
            return (byte)mh$.invokeExact(sim);
        } catch (Error | RuntimeException ex) {
            throw ex;
        } catch (Throwable ex$) {
            throw new AssertionError("should not reach here", ex$);
        }
    }

    private static class moleksimlatz_get_cycles {
        public static final FunctionDescriptor DESC = FunctionDescriptor.of(
            MolekSimlatzWrapper.C_LONG,
            MolekSimlatzWrapper.C_POINTER
        );

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("moleksimlatz_get_cycles");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * uint64_t moleksimlatz_get_cycles(const moleksimlatz *sim)
     * }
     */
    public static FunctionDescriptor moleksimlatz_get_cycles$descriptor() {
        return moleksimlatz_get_cycles.DESC;
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * uint64_t moleksimlatz_get_cycles(const moleksimlatz *sim)
     * }
     */
    public static MethodHandle moleksimlatz_get_cycles$handle() {
        return moleksimlatz_get_cycles.HANDLE;
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * uint64_t moleksimlatz_get_cycles(const moleksimlatz *sim)
     * }
     */
    public static MemorySegment moleksimlatz_get_cycles$address() {
        return moleksimlatz_get_cycles.ADDR;
    }

    /**
     * {@snippet lang=c :
     * uint64_t moleksimlatz_get_cycles(const moleksimlatz *sim)
     * }
     */
    public static long moleksimlatz_get_cycles(MemorySegment sim) {
        var mh$ = moleksimlatz_get_cycles.HANDLE;
        try {
            return (long)mh$.invokeExact(sim);
        } catch (Error | RuntimeException ex) {
            throw ex;
        } catch (Throwable ex$) {
            throw new AssertionError("should not reach here", ex$);
        }
    }

    private static class moleksimlatz_get_modules {
        public static final FunctionDescriptor DESC = FunctionDescriptor.of(
            MolekSimlatzWrapper.C_CHAR,
            MolekSimlatzWrapper.C_POINTER
        );

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("moleksimlatz_get_modules");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * uint8_t moleksimlatz_get_modules(const moleksimlatz *sim)
     * }
     */
    public static FunctionDescriptor moleksimlatz_get_modules$descriptor() {
        return moleksimlatz_get_modules.DESC;
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * uint8_t moleksimlatz_get_modules(const moleksimlatz *sim)
     * }
     */
    public static MethodHandle moleksimlatz_get_modules$handle() {
        return moleksimlatz_get_modules.HANDLE;
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * uint8_t moleksimlatz_get_modules(const moleksimlatz *sim)
     * }
     */
    public static MemorySegment moleksimlatz_get_modules$address() {
        return moleksimlatz_get_modules.ADDR;
    }

    /**
     * {@snippet lang=c :
     * uint8_t moleksimlatz_get_modules(const moleksimlatz *sim)
     * }
     */
    public static byte moleksimlatz_get_modules(MemorySegment sim) {
        var mh$ = moleksimlatz_get_modules.HANDLE;
        try {
            return (byte)mh$.invokeExact(sim);
        } catch (Error | RuntimeException ex) {
            throw ex;
        } catch (Throwable ex$) {
            throw new AssertionError("should not reach here", ex$);
        }
    }

    private static class moleksimlatz_get_symbols {
        public static final FunctionDescriptor DESC = FunctionDescriptor.of(
            MolekSimlatzWrapper.C_CHAR,
            MolekSimlatzWrapper.C_POINTER
        );

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("moleksimlatz_get_symbols");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * uint8_t moleksimlatz_get_symbols(const moleksimlatz *sim)
     * }
     */
    public static FunctionDescriptor moleksimlatz_get_symbols$descriptor() {
        return moleksimlatz_get_symbols.DESC;
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * uint8_t moleksimlatz_get_symbols(const moleksimlatz *sim)
     * }
     */
    public static MethodHandle moleksimlatz_get_symbols$handle() {
        return moleksimlatz_get_symbols.HANDLE;
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * uint8_t moleksimlatz_get_symbols(const moleksimlatz *sim)
     * }
     */
    public static MemorySegment moleksimlatz_get_symbols$address() {
        return moleksimlatz_get_symbols.ADDR;
    }

    /**
     * {@snippet lang=c :
     * uint8_t moleksimlatz_get_symbols(const moleksimlatz *sim)
     * }
     */
    public static byte moleksimlatz_get_symbols(MemorySegment sim) {
        var mh$ = moleksimlatz_get_symbols.HANDLE;
        try {
            return (byte)mh$.invokeExact(sim);
        } catch (Error | RuntimeException ex) {
            throw ex;
        } catch (Throwable ex$) {
            throw new AssertionError("should not reach here", ex$);
        }
    }

    private static class moleksimlatz_get_error {
        public static final FunctionDescriptor DESC = FunctionDescriptor.of(
            MolekSimlatzWrapper.C_POINTER,
            MolekSimlatzWrapper.C_POINTER
        );

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("moleksimlatz_get_error");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * const char *moleksimlatz_get_error(const moleksimlatz *sim)
     * }
     */
    public static FunctionDescriptor moleksimlatz_get_error$descriptor() {
        return moleksimlatz_get_error.DESC;
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * const char *moleksimlatz_get_error(const moleksimlatz *sim)
     * }
     */
    public static MethodHandle moleksimlatz_get_error$handle() {
        return moleksimlatz_get_error.HANDLE;
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * const char *moleksimlatz_get_error(const moleksimlatz *sim)
     * }
     */
    public static MemorySegment moleksimlatz_get_error$address() {
        return moleksimlatz_get_error.ADDR;
    }

    /**
     * {@snippet lang=c :
     * const char *moleksimlatz_get_error(const moleksimlatz *sim)
     * }
     */
    public static MemorySegment moleksimlatz_get_error(MemorySegment sim) {
        var mh$ = moleksimlatz_get_error.HANDLE;
        try {
            return (MemorySegment)mh$.invokeExact(sim);
        } catch (Error | RuntimeException ex) {
            throw ex;
        } catch (Throwable ex$) {
            throw new AssertionError("should not reach here", ex$);
        }
    }
}
