package org.springframework.cglib.util;

import java.util.Comparator;
import org.springframework.asm.ClassVisitor;
import org.springframework.cglib.core.AbstractClassGenerator;
import org.springframework.cglib.core.ClassesKey;
import org.springframework.cglib.core.ReflectUtils;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/util/ParallelSorter.class */
public abstract class ParallelSorter extends SorterTemplate {

    /* renamed from: a */
    protected Object[] f704a;
    private Comparer comparer;

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/util/ParallelSorter$Comparer.class */
    interface Comparer {
        int compare(int i, int i2);
    }

    public abstract ParallelSorter newInstance(Object[] objArr);

    protected ParallelSorter() {
    }

    public static ParallelSorter create(Object[] arrays) {
        Generator gen = new Generator();
        gen.setArrays(arrays);
        return gen.create();
    }

    private int len() {
        return ((Object[]) this.f704a[0]).length;
    }

    public void quickSort(int index) {
        quickSort(index, 0, len(), null);
    }

    public void quickSort(int index, int lo, int hi) {
        quickSort(index, lo, hi, null);
    }

    public void quickSort(int index, Comparator cmp) {
        quickSort(index, 0, len(), cmp);
    }

    public void quickSort(int index, int lo, int hi, Comparator cmp) {
        chooseComparer(index, cmp);
        super.quickSort(lo, hi - 1);
    }

    public void mergeSort(int index) {
        mergeSort(index, 0, len(), null);
    }

    public void mergeSort(int index, int lo, int hi) {
        mergeSort(index, lo, hi, null);
    }

    public void mergeSort(int index, Comparator cmp) {
        mergeSort(index, 0, len(), cmp);
    }

    public void mergeSort(int index, int lo, int hi, Comparator cmp) {
        chooseComparer(index, cmp);
        super.mergeSort(lo, hi - 1);
    }

    private void chooseComparer(int index, Comparator cmp) {
        Object array = this.f704a[index];
        Class type = array.getClass().getComponentType();
        if (type.equals(Integer.TYPE)) {
            this.comparer = new IntComparer((int[]) array);
            return;
        }
        if (type.equals(Long.TYPE)) {
            this.comparer = new LongComparer((long[]) array);
            return;
        }
        if (type.equals(Double.TYPE)) {
            this.comparer = new DoubleComparer((double[]) array);
            return;
        }
        if (type.equals(Float.TYPE)) {
            this.comparer = new FloatComparer((float[]) array);
            return;
        }
        if (type.equals(Short.TYPE)) {
            this.comparer = new ShortComparer((short[]) array);
            return;
        }
        if (type.equals(Byte.TYPE)) {
            this.comparer = new ByteComparer((byte[]) array);
        } else if (cmp != null) {
            this.comparer = new ComparatorComparer((Object[]) array, cmp);
        } else {
            this.comparer = new ObjectComparer((Object[]) array);
        }
    }

    @Override // org.springframework.cglib.util.SorterTemplate
    protected int compare(int i, int j) {
        return this.comparer.compare(i, j);
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/util/ParallelSorter$ComparatorComparer.class */
    static class ComparatorComparer implements Comparer {

        /* renamed from: a */
        private Object[] f706a;
        private Comparator cmp;

        public ComparatorComparer(Object[] a, Comparator cmp) {
            this.f706a = a;
            this.cmp = cmp;
        }

        @Override // org.springframework.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int j) {
            return this.cmp.compare(this.f706a[i], this.f706a[j]);
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/util/ParallelSorter$ObjectComparer.class */
    static class ObjectComparer implements Comparer {

        /* renamed from: a */
        private Object[] f711a;

        public ObjectComparer(Object[] a) {
            this.f711a = a;
        }

        @Override // org.springframework.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int j) {
            return ((Comparable) this.f711a[i]).compareTo(this.f711a[j]);
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/util/ParallelSorter$IntComparer.class */
    static class IntComparer implements Comparer {

        /* renamed from: a */
        private int[] f709a;

        public IntComparer(int[] a) {
            this.f709a = a;
        }

        @Override // org.springframework.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int j) {
            return this.f709a[i] - this.f709a[j];
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/util/ParallelSorter$LongComparer.class */
    static class LongComparer implements Comparer {

        /* renamed from: a */
        private long[] f710a;

        public LongComparer(long[] a) {
            this.f710a = a;
        }

        @Override // org.springframework.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int j) {
            long vi = this.f710a[i];
            long vj = this.f710a[j];
            if (vi == vj) {
                return 0;
            }
            return vi > vj ? 1 : -1;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/util/ParallelSorter$FloatComparer.class */
    static class FloatComparer implements Comparer {

        /* renamed from: a */
        private float[] f708a;

        public FloatComparer(float[] a) {
            this.f708a = a;
        }

        @Override // org.springframework.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int j) {
            float vi = this.f708a[i];
            float vj = this.f708a[j];
            if (vi == vj) {
                return 0;
            }
            return vi > vj ? 1 : -1;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/util/ParallelSorter$DoubleComparer.class */
    static class DoubleComparer implements Comparer {

        /* renamed from: a */
        private double[] f707a;

        public DoubleComparer(double[] a) {
            this.f707a = a;
        }

        @Override // org.springframework.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int j) {
            double vi = this.f707a[i];
            double vj = this.f707a[j];
            if (vi == vj) {
                return 0;
            }
            return vi > vj ? 1 : -1;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/util/ParallelSorter$ShortComparer.class */
    static class ShortComparer implements Comparer {

        /* renamed from: a */
        private short[] f712a;

        public ShortComparer(short[] a) {
            this.f712a = a;
        }

        @Override // org.springframework.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int j) {
            return this.f712a[i] - this.f712a[j];
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/util/ParallelSorter$ByteComparer.class */
    static class ByteComparer implements Comparer {

        /* renamed from: a */
        private byte[] f705a;

        public ByteComparer(byte[] a) {
            this.f705a = a;
        }

        @Override // org.springframework.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int j) {
            return this.f705a[i] - this.f705a[j];
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-core-5.3.23.jar:org/springframework/cglib/util/ParallelSorter$Generator.class */
    public static class Generator extends AbstractClassGenerator {
        private static final AbstractClassGenerator.Source SOURCE = new AbstractClassGenerator.Source(ParallelSorter.class.getName());
        private Object[] arrays;

        public Generator() {
            super(SOURCE);
        }

        @Override // org.springframework.cglib.core.AbstractClassGenerator
        protected ClassLoader getDefaultClassLoader() {
            return null;
        }

        public void setArrays(Object[] arrays) {
            this.arrays = arrays;
        }

        public ParallelSorter create() {
            return (ParallelSorter) super.create(ClassesKey.create(this.arrays));
        }

        @Override // org.springframework.cglib.core.ClassGenerator
        public void generateClass(ClassVisitor v) throws Exception {
            if (this.arrays.length == 0) {
                throw new IllegalArgumentException("No arrays specified to sort");
            }
            for (int i = 0; i < this.arrays.length; i++) {
                if (!this.arrays[i].getClass().isArray()) {
                    throw new IllegalArgumentException(this.arrays[i].getClass() + " is not an array");
                }
            }
            new ParallelSorterEmitter(v, getClassName(), this.arrays);
        }

        @Override // org.springframework.cglib.core.AbstractClassGenerator
        protected Object firstInstance(Class type) {
            return ((ParallelSorter) ReflectUtils.newInstance(type)).newInstance(this.arrays);
        }

        @Override // org.springframework.cglib.core.AbstractClassGenerator
        protected Object nextInstance(Object instance) {
            return ((ParallelSorter) instance).newInstance(this.arrays);
        }
    }
}
