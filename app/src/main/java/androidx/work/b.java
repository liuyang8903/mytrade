package androidx.work;

import defpackage.aa0;
import defpackage.c41;
import defpackage.e91;
import defpackage.i8;
import defpackage.j10;
import defpackage.lr0;
import defpackage.s32;
import defpackage.sa0;
import defpackage.v00;
import defpackage.v11;
import defpackage.z41;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class b {
    public static final C0055b b = new C0055b(null);
    public static final b c = new a().a();
    private final Map a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        private final Map a = new LinkedHashMap();

        private final a f(String str, Object obj) {
            this.a.put(str, obj);
            return this;
        }

        public final b a() {
            b bVar = new b(this.a);
            b.b.e(bVar);
            return bVar;
        }

        public final a b(String str, Object obj) {
            v11.e(str, "key");
            Map map = this.a;
            if (obj == null) {
                obj = null;
            } else {
                c41 b = s32.b(obj.getClass());
                if (!(v11.a(b, s32.b(Boolean.TYPE)) ? true : v11.a(b, s32.b(Byte.TYPE)) ? true : v11.a(b, s32.b(Integer.TYPE)) ? true : v11.a(b, s32.b(Long.TYPE)) ? true : v11.a(b, s32.b(Float.TYPE)) ? true : v11.a(b, s32.b(Double.TYPE)) ? true : v11.a(b, s32.b(String.class)) ? true : v11.a(b, s32.b(Boolean[].class)) ? true : v11.a(b, s32.b(Byte[].class)) ? true : v11.a(b, s32.b(Integer[].class)) ? true : v11.a(b, s32.b(Long[].class)) ? true : v11.a(b, s32.b(Float[].class)) ? true : v11.a(b, s32.b(Double[].class)) ? true : v11.a(b, s32.b(String[].class)))) {
                    if (v11.a(b, s32.b(boolean[].class))) {
                        obj = aa0.h((boolean[]) obj);
                    } else if (v11.a(b, s32.b(byte[].class))) {
                        obj = aa0.i((byte[]) obj);
                    } else if (v11.a(b, s32.b(int[].class))) {
                        obj = aa0.l((int[]) obj);
                    } else if (v11.a(b, s32.b(long[].class))) {
                        obj = aa0.m((long[]) obj);
                    } else if (v11.a(b, s32.b(float[].class))) {
                        obj = aa0.k((float[]) obj);
                    } else {
                        if (!v11.a(b, s32.b(double[].class))) {
                            throw new IllegalArgumentException("Key " + str + " has invalid type " + b);
                        }
                        obj = aa0.j((double[]) obj);
                    }
                }
            }
            map.put(str, obj);
            return this;
        }

        public final a c(b bVar) {
            v11.e(bVar, "data");
            d(bVar.a);
            return this;
        }

        public final a d(Map map) {
            v11.e(map, "values");
            for (Map.Entry entry : map.entrySet()) {
                b((String) entry.getKey(), entry.getValue());
            }
            return this;
        }

        public final a e(String str, byte[] bArr) {
            Byte[] i;
            v11.e(str, "key");
            v11.e(bArr, "value");
            Map map = this.a;
            i = aa0.i(bArr);
            map.put(str, i);
            return this;
        }

        public final a g(String str, int i) {
            v11.e(str, "key");
            return f(str, Integer.valueOf(i));
        }

        public final a h(String str, String str2) {
            v11.e(str, "key");
            return f(str, str2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: androidx.work.b$b, reason: collision with other inner class name */
    public static final class C0055b {
        public /* synthetic */ C0055b(sa0 sa0Var) {
            this();
        }

        private static final boolean b(ByteArrayInputStream byteArrayInputStream) {
            byte[] bArr = new byte[2];
            byteArrayInputStream.read(bArr);
            byte b = (byte) (-21267);
            boolean z = false;
            if (bArr[0] == ((byte) 16777132) && bArr[1] == b) {
                z = true;
            }
            byteArrayInputStream.reset();
            return z;
        }

        private static final void c(DataInputStream dataInputStream) {
            short readShort = dataInputStream.readShort();
            if (readShort != -21521) {
                throw new IllegalStateException(("Magic number doesn't match: " + ((int) readShort)).toString());
            }
            short readShort2 = dataInputStream.readShort();
            if (readShort2 == 1) {
                return;
            }
            throw new IllegalStateException(("Unsupported version number: " + ((int) readShort2)).toString());
        }

        private static final Object d(DataInputStream dataInputStream, byte b) {
            if (b == 0) {
                return null;
            }
            if (b == 1) {
                return Boolean.valueOf(dataInputStream.readBoolean());
            }
            if (b == 2) {
                return Byte.valueOf(dataInputStream.readByte());
            }
            if (b == 3) {
                return Integer.valueOf(dataInputStream.readInt());
            }
            if (b == 4) {
                return Long.valueOf(dataInputStream.readLong());
            }
            if (b == 5) {
                return Float.valueOf(dataInputStream.readFloat());
            }
            if (b == 6) {
                return Double.valueOf(dataInputStream.readDouble());
            }
            if (b == 7) {
                return dataInputStream.readUTF();
            }
            int i = 0;
            if (b == 8) {
                int readInt = dataInputStream.readInt();
                Boolean[] boolArr = new Boolean[readInt];
                while (i < readInt) {
                    boolArr[i] = Boolean.valueOf(dataInputStream.readBoolean());
                    i++;
                }
                return boolArr;
            }
            if (b == 9) {
                int readInt2 = dataInputStream.readInt();
                Byte[] bArr = new Byte[readInt2];
                while (i < readInt2) {
                    bArr[i] = Byte.valueOf(dataInputStream.readByte());
                    i++;
                }
                return bArr;
            }
            if (b == 10) {
                int readInt3 = dataInputStream.readInt();
                Integer[] numArr = new Integer[readInt3];
                while (i < readInt3) {
                    numArr[i] = Integer.valueOf(dataInputStream.readInt());
                    i++;
                }
                return numArr;
            }
            if (b == 11) {
                int readInt4 = dataInputStream.readInt();
                Long[] lArr = new Long[readInt4];
                while (i < readInt4) {
                    lArr[i] = Long.valueOf(dataInputStream.readLong());
                    i++;
                }
                return lArr;
            }
            if (b == 12) {
                int readInt5 = dataInputStream.readInt();
                Float[] fArr = new Float[readInt5];
                while (i < readInt5) {
                    fArr[i] = Float.valueOf(dataInputStream.readFloat());
                    i++;
                }
                return fArr;
            }
            if (b == 13) {
                int readInt6 = dataInputStream.readInt();
                Double[] dArr = new Double[readInt6];
                while (i < readInt6) {
                    dArr[i] = Double.valueOf(dataInputStream.readDouble());
                    i++;
                }
                return dArr;
            }
            if (b != 14) {
                throw new IllegalStateException("Unsupported type " + ((int) b));
            }
            int readInt7 = dataInputStream.readInt();
            String[] strArr = new String[readInt7];
            while (i < readInt7) {
                String readUTF = dataInputStream.readUTF();
                if (v11.a(readUTF, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                    readUTF = null;
                }
                strArr[i] = readUTF;
                i++;
            }
            return strArr;
        }

        private static final void f(DataOutputStream dataOutputStream, Object[] objArr) {
            int i;
            c41 b = s32.b(objArr.getClass());
            if (v11.a(b, s32.b(Boolean[].class))) {
                i = 8;
            } else if (v11.a(b, s32.b(Byte[].class))) {
                i = 9;
            } else if (v11.a(b, s32.b(Integer[].class))) {
                i = 10;
            } else if (v11.a(b, s32.b(Long[].class))) {
                i = 11;
            } else if (v11.a(b, s32.b(Float[].class))) {
                i = 12;
            } else if (v11.a(b, s32.b(Double[].class))) {
                i = 13;
            } else {
                if (!v11.a(b, s32.b(String[].class))) {
                    throw new IllegalArgumentException("Unsupported value type " + s32.b(objArr.getClass()).a());
                }
                i = 14;
            }
            dataOutputStream.writeByte(i);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj : objArr) {
                if (i == 8) {
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i == 9) {
                    Byte b2 = obj instanceof Byte ? (Byte) obj : null;
                    dataOutputStream.writeByte(b2 != null ? b2.byteValue() : (byte) 0);
                } else if (i == 10) {
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i == 11) {
                    Long l = obj instanceof Long ? (Long) obj : null;
                    dataOutputStream.writeLong(l != null ? l.longValue() : 0L);
                } else if (i == 12) {
                    Float f = obj instanceof Float ? (Float) obj : null;
                    dataOutputStream.writeFloat(f != null ? f.floatValue() : 0.0f);
                } else if (i == 13) {
                    Double d = obj instanceof Double ? (Double) obj : null;
                    dataOutputStream.writeDouble(d != null ? d.doubleValue() : 0.0d);
                } else if (i == 14) {
                    String str = obj instanceof String ? (String) obj : null;
                    if (str == null) {
                        str = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str);
                }
            }
        }

        private static final void g(DataOutputStream dataOutputStream, String str, Object obj) {
            if (obj == null) {
                dataOutputStream.writeByte(0);
            } else if (obj instanceof Boolean) {
                dataOutputStream.writeByte(1);
                dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                dataOutputStream.writeByte(2);
                dataOutputStream.writeByte(((Number) obj).byteValue());
            } else if (obj instanceof Integer) {
                dataOutputStream.writeByte(3);
                dataOutputStream.writeInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                dataOutputStream.writeByte(4);
                dataOutputStream.writeLong(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                dataOutputStream.writeByte(5);
                dataOutputStream.writeFloat(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                dataOutputStream.writeByte(6);
                dataOutputStream.writeDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                dataOutputStream.writeByte(7);
                dataOutputStream.writeUTF((String) obj);
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalArgumentException("Unsupported value type " + s32.b(obj.getClass()).b());
                }
                f(dataOutputStream, (Object[]) obj);
            }
            dataOutputStream.writeUTF(str);
        }

        private static final void h(DataOutputStream dataOutputStream) {
            dataOutputStream.writeShort(-21521);
            dataOutputStream.writeShort(1);
        }

        public final b a(byte[] bArr) {
            String str;
            String str2;
            v11.e(bArr, "bytes");
            if (bArr.length > 10240) {
                throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
            }
            if (bArr.length == 0) {
                return b.c;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                int i = 0;
                if (b(byteArrayInputStream)) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        int readInt = objectInputStream.readInt();
                        while (i < readInt) {
                            String readUTF = objectInputStream.readUTF();
                            v11.d(readUTF, "readUTF()");
                            linkedHashMap.put(readUTF, objectInputStream.readObject());
                            i++;
                        }
                        v00.a(objectInputStream, null);
                    } finally {
                    }
                } else {
                    DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                    try {
                        c(dataInputStream);
                        int readInt2 = dataInputStream.readInt();
                        while (i < readInt2) {
                            Object d = d(dataInputStream, dataInputStream.readByte());
                            String readUTF2 = dataInputStream.readUTF();
                            v11.d(readUTF2, "key");
                            linkedHashMap.put(readUTF2, d);
                            i++;
                        }
                        v00.a(dataInputStream, null);
                    } finally {
                    }
                }
            } catch (IOException e) {
                str2 = aa0.a;
                e91.e().d(str2, "Error in Data#fromByteArray: ", e);
            } catch (ClassNotFoundException e2) {
                str = aa0.a;
                e91.e().d(str, "Error in Data#fromByteArray: ", e2);
            }
            return new b(linkedHashMap);
        }

        public final byte[] e(b bVar) {
            String str;
            v11.e(bVar, "data");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    h(dataOutputStream);
                    dataOutputStream.writeInt(bVar.h());
                    for (Map.Entry entry : bVar.a.entrySet()) {
                        g(dataOutputStream, (String) entry.getKey(), entry.getValue());
                    }
                    dataOutputStream.flush();
                    if (dataOutputStream.size() > 10240) {
                        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    v00.a(dataOutputStream, null);
                    v11.d(byteArray, "{\n                ByteAr…          }\n            }");
                    return byteArray;
                } finally {
                }
            } catch (IOException e) {
                str = aa0.a;
                e91.e().d(str, "Error in Data#toByteArray: ", e);
                return new byte[0];
            }
        }

        private C0055b() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c extends z41 implements lr0 {
        final /* synthetic */ Object n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj) {
            super(1);
            this.n = obj;
        }

        public final Object a(int i) {
            Object obj = ((Object[]) this.n)[i];
            if (obj != null) {
                return (Byte) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Byte");
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends z41 implements lr0 {
        public static final d n = new d();

        d() {
            super(1);
        }

        @Override // defpackage.lr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence g(Map.Entry entry) {
            v11.e(entry, "<name for destructuring parameter 0>");
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" : ");
            if (value instanceof Object[]) {
                value = Arrays.toString((Object[]) value);
                v11.d(value, "toString(this)");
            }
            sb.append(value);
            return sb.toString();
        }
    }

    public b(b bVar) {
        v11.e(bVar, "other");
        this.a = new HashMap(bVar.a);
    }

    public static final b b(byte[] bArr) {
        return b.a(bArr);
    }

    public static final byte[] i(b bVar) {
        return b.e(bVar);
    }

    public final byte[] c(String str) {
        v11.e(str, "key");
        Object obj = this.a.get(str);
        if (!(obj instanceof Object[])) {
            return null;
        }
        int length = ((Object[]) obj).length;
        c cVar = new c(obj);
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = ((Number) cVar.g(Integer.valueOf(i))).byteValue();
        }
        return bArr;
    }

    public final int d(String str, int i) {
        v11.e(str, "key");
        Object valueOf = Integer.valueOf(i);
        Object obj = this.a.get(str);
        if (obj instanceof Integer) {
            valueOf = obj;
        }
        return ((Number) valueOf).intValue();
    }

    public final Map e() {
        Map unmodifiableMap = Collections.unmodifiableMap(this.a);
        v11.d(unmodifiableMap, "unmodifiableMap(values)");
        return unmodifiableMap;
    }

    public boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj == null || !v11.a(b.class, obj.getClass())) {
            return false;
        }
        b bVar = (b) obj;
        Set<String> keySet = this.a.keySet();
        if (!v11.a(keySet, bVar.a.keySet())) {
            return false;
        }
        for (String str : keySet) {
            Object obj2 = this.a.get(str);
            Object obj3 = bVar.a.get(str);
            if (obj2 == null || obj3 == null) {
                z = obj2 == obj3;
            } else {
                if (obj2 instanceof Object[]) {
                    Object[] objArr = (Object[]) obj2;
                    if (obj3 instanceof Object[]) {
                        z = i8.d(objArr, (Object[]) obj3);
                    }
                }
                z = v11.a(obj2, obj3);
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public final String f(String str) {
        v11.e(str, "key");
        Object obj = this.a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final boolean g(String str, Class cls) {
        v11.e(str, "key");
        v11.e(cls, "klass");
        Object obj = this.a.get(str);
        return obj != null && cls.isAssignableFrom(obj.getClass());
    }

    public final int h() {
        return this.a.size();
    }

    public int hashCode() {
        int i = 0;
        for (Map.Entry entry : this.a.entrySet()) {
            Object value = entry.getValue();
            i += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ i8.b((Object[]) value) : entry.hashCode();
        }
        return i * 31;
    }

    public String toString() {
        String str = "Data {" + j10.X(this.a.entrySet(), null, null, null, 0, null, d.n, 31, null) + "}";
        v11.d(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    public b(Map map) {
        v11.e(map, "values");
        this.a = new HashMap(map);
    }
}
