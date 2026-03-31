package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ur1 {
    public static final b c = new b(null);
    public static final ur1 d = new b61();
    public static final ur1 e = new a();
    public static final ur1 f = new w51();
    public static final ur1 g = new a61();
    public static final ur1 h = new we1();
    public static final ur1 i = new se1();
    public static final ur1 j = new ve1();
    public static final ur1 k = new gr0();
    public static final ur1 l = new xq0();
    public static final ur1 m = new er0();
    public static final ur1 n = new wf();
    public static final ur1 o = new uf();
    public static final ur1 p = new vf();
    public static final ur1 q = new pu2();
    public static final ur1 r = new mu2();
    public static final ur1 s = new ou2();
    private final boolean a;
    private final String b = "nav_type";

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends ur1 {
        a() {
            super(false);
        }

        @Override // defpackage.ur1
        public String b() {
            return "reference";
        }

        @Override // defpackage.ur1
        public /* bridge */ /* synthetic */ void h(Bundle bundle, String str, Object obj) {
            m(bundle, str, ((Number) obj).intValue());
        }

        @Override // defpackage.ur1
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Integer a(Bundle bundle, String str) {
            k61.e(bundle, "bundle");
            k61.e(str, "key");
            return Integer.valueOf(bj2.j(bj2.a(bundle), str));
        }

        @Override // defpackage.ur1
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer l(String str) {
            int parseInt;
            k61.e(str, "value");
            if (vu2.H(str, "0x", false, 2, null)) {
                String substring = str.substring(2);
                k61.d(substring, "substring(...)");
                parseInt = Integer.parseInt(substring, pl.a(16));
            } else {
                parseInt = Integer.parseInt(str);
            }
            return Integer.valueOf(parseInt);
        }

        public void m(Bundle bundle, String str, int i) {
            k61.e(bundle, "bundle");
            k61.e(str, "key");
            mj2.g(mj2.a(bundle), str, i);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        public ur1 a(String str, String str2) {
            String str3;
            ur1 a = vr1.a(str);
            if (a != null) {
                return a;
            }
            ur1 ur1Var = ur1.e;
            if (k61.a(ur1Var.b(), str)) {
                return ur1Var;
            }
            if (str == null || str.length() == 0) {
                return ur1.q;
            }
            try {
                if (!vu2.H(str, ".", false, 2, null) || str2 == null) {
                    str3 = str;
                } else {
                    str3 = str2 + str;
                }
                boolean w = vu2.w(str, "[]", false, 2, null);
                if (w) {
                    str3 = str3.substring(0, str3.length() - 2);
                    k61.d(str3, "substring(...)");
                }
                Class<?> cls = Class.forName(str3);
                k61.b(cls);
                ur1 d = d(cls, w);
                if (d != null) {
                    return d;
                }
                throw new IllegalArgumentException((str3 + " is not Serializable or Parcelable.").toString());
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        public final ur1 b(String str) {
            k61.e(str, "value");
            return vr1.b(str);
        }

        public final ur1 c(Object obj) {
            ur1 c = vr1.c(obj);
            if (c != null) {
                return c;
            }
            if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                ur1 ur1Var = ur1.r;
                k61.c(ur1Var, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return ur1Var;
            }
            k61.b(obj);
            if (obj.getClass().isArray()) {
                Class<?> componentType = obj.getClass().getComponentType();
                k61.b(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Class<?> componentType2 = obj.getClass().getComponentType();
                    k61.c(componentType2, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                    return new d(componentType2);
                }
            }
            if (obj.getClass().isArray()) {
                Class<?> componentType3 = obj.getClass().getComponentType();
                k61.b(componentType3);
                if (Serializable.class.isAssignableFrom(componentType3)) {
                    Class<?> componentType4 = obj.getClass().getComponentType();
                    k61.c(componentType4, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                    return new f(componentType4);
                }
            }
            if (obj instanceof Parcelable) {
                return new e(obj.getClass());
            }
            if (obj instanceof Enum) {
                return new c(obj.getClass());
            }
            if (obj instanceof Serializable) {
                return new g(obj.getClass());
            }
            throw new IllegalArgumentException("Object of type " + obj.getClass().getName() + " is not supported for navigation arguments.");
        }

        public final ur1 d(Class cls, boolean z) {
            k61.e(cls, "clazz");
            if (Parcelable.class.isAssignableFrom(cls)) {
                return z ? new d(cls) : new e(cls);
            }
            if (Enum.class.isAssignableFrom(cls) && !z) {
                return new c(cls);
            }
            if (Serializable.class.isAssignableFrom(cls)) {
                return z ? new f(cls) : new g(cls);
            }
            return null;
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c extends g {
        private final Class u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Class cls) {
            super(false, cls);
            k61.e(cls, "type");
            if (cls.isEnum()) {
                this.u = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
        }

        @Override // ur1.g, defpackage.ur1
        public String b() {
            String name = this.u.getName();
            k61.d(name, "getName(...)");
            return name;
        }

        @Override // ur1.g
        /* renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Enum l(String str) {
            Object obj;
            k61.e(str, "value");
            Object[] enumConstants = this.u.getEnumConstants();
            k61.d(enumConstants, "getEnumConstants(...)");
            int length = enumConstants.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    obj = null;
                    break;
                }
                obj = enumConstants[i];
                if (vu2.x(((Enum) obj).name(), str, true)) {
                    break;
                }
                i++;
            }
            Enum r3 = (Enum) obj;
            if (r3 != null) {
                return r3;
            }
            throw new IllegalArgumentException("Enum value " + str + " not found for type " + this.u.getName() + '.');
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d extends ur1 {
        private final Class t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Class cls) {
            super(true);
            k61.e(cls, "type");
            if (!Parcelable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Parcelable.").toString());
            }
            try {
                Class<?> cls2 = Class.forName("[L" + cls.getName() + ';');
                k61.c(cls2, "null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.ParcelableArrayType>>");
                this.t = cls2;
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // defpackage.ur1
        public String b() {
            String name = this.t.getName();
            k61.d(name, "getName(...)");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !k61.a(d.class, obj.getClass())) {
                return false;
            }
            return k61.a(this.t, ((d) obj).t);
        }

        public int hashCode() {
            return this.t.hashCode();
        }

        @Override // defpackage.ur1
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Parcelable[] a(Bundle bundle, String str) {
            k61.e(bundle, "bundle");
            k61.e(str, "key");
            return (Parcelable[]) bundle.get(str);
        }

        @Override // defpackage.ur1
        public Parcelable[] l(String str) {
            k61.e(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // defpackage.ur1
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String str, Parcelable[] parcelableArr) {
            k61.e(bundle, "bundle");
            k61.e(str, "key");
            this.t.cast(parcelableArr);
            bundle.putParcelableArray(str, parcelableArr);
        }

        @Override // defpackage.ur1
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean j(Parcelable[] parcelableArr, Parcelable[] parcelableArr2) {
            return f8.d(parcelableArr, parcelableArr2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class e extends ur1 {
        private final Class t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Class cls) {
            super(true);
            k61.e(cls, "type");
            if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
                this.t = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " does not implement Parcelable or Serializable.").toString());
        }

        @Override // defpackage.ur1
        public Object a(Bundle bundle, String str) {
            k61.e(bundle, "bundle");
            k61.e(str, "key");
            return bundle.get(str);
        }

        @Override // defpackage.ur1
        public String b() {
            String name = this.t.getName();
            k61.d(name, "getName(...)");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !k61.a(e.class, obj.getClass())) {
                return false;
            }
            return k61.a(this.t, ((e) obj).t);
        }

        @Override // defpackage.ur1
        /* renamed from: f */
        public Object l(String str) {
            k61.e(str, "value");
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        @Override // defpackage.ur1
        public void h(Bundle bundle, String str, Object obj) {
            k61.e(bundle, "bundle");
            k61.e(str, "key");
            this.t.cast(obj);
            if (obj == null || (obj instanceof Parcelable)) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            }
        }

        public int hashCode() {
            return this.t.hashCode();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class f extends ur1 {
        private final Class t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Class cls) {
            super(true);
            k61.e(cls, "type");
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
            }
            try {
                Class<?> cls2 = Class.forName("[L" + cls.getName() + ';');
                k61.c(cls2, "null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.SerializableArrayType>>");
                this.t = cls2;
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // defpackage.ur1
        public String b() {
            String name = this.t.getName();
            k61.d(name, "getName(...)");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !k61.a(f.class, obj.getClass())) {
                return false;
            }
            return k61.a(this.t, ((f) obj).t);
        }

        public int hashCode() {
            return this.t.hashCode();
        }

        @Override // defpackage.ur1
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Serializable[] a(Bundle bundle, String str) {
            k61.e(bundle, "bundle");
            k61.e(str, "key");
            return (Serializable[]) bundle.get(str);
        }

        @Override // defpackage.ur1
        public Serializable[] l(String str) {
            k61.e(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ur1
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String str, Serializable[] serializableArr) {
            k61.e(bundle, "bundle");
            k61.e(str, "key");
            this.t.cast(serializableArr);
            bundle.putSerializable(str, serializableArr);
        }

        @Override // defpackage.ur1
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean j(Serializable[] serializableArr, Serializable[] serializableArr2) {
            return f8.d(serializableArr, serializableArr2);
        }
    }

    public ur1(boolean z) {
        this.a = z;
    }

    public abstract Object a(Bundle bundle, String str);

    public abstract String b();

    public boolean c() {
        return this.a;
    }

    public final Object d(Bundle bundle, String str, String str2) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        k61.e(str2, "value");
        return vr1.d(this, bundle, str, str2);
    }

    public final Object e(Bundle bundle, String str, String str2, Object obj) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        return vr1.e(this, bundle, str, str2, obj);
    }

    /* renamed from: f */
    public abstract Object l(String str);

    public Object g(String str, Object obj) {
        k61.e(str, "value");
        return l(str);
    }

    public abstract void h(Bundle bundle, String str, Object obj);

    public String i(Object obj) {
        return String.valueOf(obj);
    }

    public boolean j(Object obj, Object obj2) {
        return k61.a(obj, obj2);
    }

    public String toString() {
        return b();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class g extends ur1 {
        private final Class t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Class cls) {
            super(true);
            k61.e(cls, "type");
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
            }
            if (!cls.isEnum()) {
                this.t = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " is an Enum. You should use EnumType instead.").toString());
        }

        @Override // defpackage.ur1
        public String b() {
            String name = this.t.getName();
            k61.d(name, "getName(...)");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof g) {
                return k61.a(this.t, ((g) obj).t);
            }
            return false;
        }

        public int hashCode() {
            return this.t.hashCode();
        }

        @Override // defpackage.ur1
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Serializable a(Bundle bundle, String str) {
            k61.e(bundle, "bundle");
            k61.e(str, "key");
            return (Serializable) bundle.get(str);
        }

        @Override // defpackage.ur1
        public Serializable l(String str) {
            k61.e(str, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        @Override // defpackage.ur1
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String str, Serializable serializable) {
            k61.e(bundle, "bundle");
            k61.e(str, "key");
            k61.e(serializable, "value");
            this.t.cast(serializable);
            bundle.putSerializable(str, serializable);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z, Class cls) {
            super(z);
            k61.e(cls, "type");
            if (Serializable.class.isAssignableFrom(cls)) {
                this.t = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
    }
}
