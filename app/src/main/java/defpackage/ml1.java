package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ml1 {
    public static final b c = new b(null);
    public static final ml1 d = new q11();
    public static final ml1 e = new a();
    public static final ml1 f = new l11();
    public static final ml1 g = new p11();
    public static final ml1 h = new u91();
    public static final ml1 i = new q91();
    public static final ml1 j = new t91();
    public static final ml1 k = new qn0();
    public static final ml1 l = new mn0();
    public static final ml1 m = new pn0();
    public static final ml1 n = new nf();
    public static final ml1 o = new lf();
    public static final ml1 p = new mf();
    public static final ml1 q = new si2();
    public static final ml1 r = new pi2();
    public static final ml1 s = new ri2();
    private final boolean a;
    private final String b = "nav_type";

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends ml1 {
        a() {
            super(false);
        }

        @Override // defpackage.ml1
        public String b() {
            return "reference";
        }

        @Override // defpackage.ml1
        public /* bridge */ /* synthetic */ void h(Bundle bundle, String str, Object obj) {
            m(bundle, str, ((Number) obj).intValue());
        }

        @Override // defpackage.ml1
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Integer a(Bundle bundle, String str) {
            v11.e(bundle, "bundle");
            v11.e(str, "key");
            return Integer.valueOf(l82.j(l82.a(bundle), str));
        }

        @Override // defpackage.ml1
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer l(String str) {
            int parseInt;
            v11.e(str, "value");
            if (yi2.B(str, "0x", false, 2, null)) {
                String substring = str.substring(2);
                v11.d(substring, "substring(...)");
                parseInt = Integer.parseInt(substring, xk.a(16));
            } else {
                parseInt = Integer.parseInt(str);
            }
            return Integer.valueOf(parseInt);
        }

        public void m(Bundle bundle, String str, int i) {
            v11.e(bundle, "bundle");
            v11.e(str, "key");
            w82.g(w82.a(bundle), str, i);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        public ml1 a(String str, String str2) {
            String str3;
            ml1 a = nl1.a(str);
            if (a != null) {
                return a;
            }
            ml1 ml1Var = ml1.e;
            if (v11.a(ml1Var.b(), str)) {
                return ml1Var;
            }
            if (str == null || str.length() == 0) {
                return ml1.q;
            }
            try {
                if (!yi2.B(str, ".", false, 2, null) || str2 == null) {
                    str3 = str;
                } else {
                    str3 = str2 + str;
                }
                boolean q = yi2.q(str, "[]", false, 2, null);
                if (q) {
                    str3 = str3.substring(0, str3.length() - 2);
                    v11.d(str3, "substring(...)");
                }
                Class<?> cls = Class.forName(str3);
                v11.b(cls);
                ml1 d = d(cls, q);
                if (d != null) {
                    return d;
                }
                throw new IllegalArgumentException((str3 + " is not Serializable or Parcelable.").toString());
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        public final ml1 b(String str) {
            v11.e(str, "value");
            return nl1.b(str);
        }

        public final ml1 c(Object obj) {
            ml1 c = nl1.c(obj);
            if (c != null) {
                return c;
            }
            if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                ml1 ml1Var = ml1.r;
                v11.c(ml1Var, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return ml1Var;
            }
            v11.b(obj);
            if (obj.getClass().isArray()) {
                Class<?> componentType = obj.getClass().getComponentType();
                v11.b(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Class<?> componentType2 = obj.getClass().getComponentType();
                    v11.c(componentType2, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                    return new d(componentType2);
                }
            }
            if (obj.getClass().isArray()) {
                Class<?> componentType3 = obj.getClass().getComponentType();
                v11.b(componentType3);
                if (Serializable.class.isAssignableFrom(componentType3)) {
                    Class<?> componentType4 = obj.getClass().getComponentType();
                    v11.c(componentType4, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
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

        public final ml1 d(Class cls, boolean z) {
            v11.e(cls, "clazz");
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c extends g {
        private final Class u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Class cls) {
            super(false, cls);
            v11.e(cls, "type");
            if (cls.isEnum()) {
                this.u = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
        }

        @Override // ml1.g, defpackage.ml1
        public String b() {
            String name = this.u.getName();
            v11.d(name, "getName(...)");
            return name;
        }

        @Override // ml1.g
        /* renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Enum l(String str) {
            Object obj;
            v11.e(str, "value");
            Object[] enumConstants = this.u.getEnumConstants();
            v11.d(enumConstants, "getEnumConstants(...)");
            int length = enumConstants.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    obj = null;
                    break;
                }
                obj = enumConstants[i];
                if (yi2.r(((Enum) obj).name(), str, true)) {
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class d extends ml1 {
        private final Class t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Class cls) {
            super(true);
            v11.e(cls, "type");
            if (!Parcelable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Parcelable.").toString());
            }
            try {
                Class<?> cls2 = Class.forName("[L" + cls.getName() + ';');
                v11.c(cls2, "null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.ParcelableArrayType>>");
                this.t = cls2;
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // defpackage.ml1
        public String b() {
            String name = this.t.getName();
            v11.d(name, "getName(...)");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !v11.a(d.class, obj.getClass())) {
                return false;
            }
            return v11.a(this.t, ((d) obj).t);
        }

        public int hashCode() {
            return this.t.hashCode();
        }

        @Override // defpackage.ml1
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Parcelable[] a(Bundle bundle, String str) {
            v11.e(bundle, "bundle");
            v11.e(str, "key");
            return (Parcelable[]) bundle.get(str);
        }

        @Override // defpackage.ml1
        public Parcelable[] l(String str) {
            v11.e(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // defpackage.ml1
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String str, Parcelable[] parcelableArr) {
            v11.e(bundle, "bundle");
            v11.e(str, "key");
            this.t.cast(parcelableArr);
            bundle.putParcelableArray(str, parcelableArr);
        }

        @Override // defpackage.ml1
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean j(Parcelable[] parcelableArr, Parcelable[] parcelableArr2) {
            return i8.d(parcelableArr, parcelableArr2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class e extends ml1 {
        private final Class t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Class cls) {
            super(true);
            v11.e(cls, "type");
            if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
                this.t = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " does not implement Parcelable or Serializable.").toString());
        }

        @Override // defpackage.ml1
        public Object a(Bundle bundle, String str) {
            v11.e(bundle, "bundle");
            v11.e(str, "key");
            return bundle.get(str);
        }

        @Override // defpackage.ml1
        public String b() {
            String name = this.t.getName();
            v11.d(name, "getName(...)");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !v11.a(e.class, obj.getClass())) {
                return false;
            }
            return v11.a(this.t, ((e) obj).t);
        }

        @Override // defpackage.ml1
        /* renamed from: f */
        public Object l(String str) {
            v11.e(str, "value");
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        @Override // defpackage.ml1
        public void h(Bundle bundle, String str, Object obj) {
            v11.e(bundle, "bundle");
            v11.e(str, "key");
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class f extends ml1 {
        private final Class t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Class cls) {
            super(true);
            v11.e(cls, "type");
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
            }
            try {
                Class<?> cls2 = Class.forName("[L" + cls.getName() + ';');
                v11.c(cls2, "null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.SerializableArrayType>>");
                this.t = cls2;
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // defpackage.ml1
        public String b() {
            String name = this.t.getName();
            v11.d(name, "getName(...)");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !v11.a(f.class, obj.getClass())) {
                return false;
            }
            return v11.a(this.t, ((f) obj).t);
        }

        public int hashCode() {
            return this.t.hashCode();
        }

        @Override // defpackage.ml1
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Serializable[] a(Bundle bundle, String str) {
            v11.e(bundle, "bundle");
            v11.e(str, "key");
            return (Serializable[]) bundle.get(str);
        }

        @Override // defpackage.ml1
        public Serializable[] l(String str) {
            v11.e(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ml1
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String str, Serializable[] serializableArr) {
            v11.e(bundle, "bundle");
            v11.e(str, "key");
            this.t.cast(serializableArr);
            bundle.putSerializable(str, serializableArr);
        }

        @Override // defpackage.ml1
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean j(Serializable[] serializableArr, Serializable[] serializableArr2) {
            return i8.d(serializableArr, serializableArr2);
        }
    }

    public ml1(boolean z) {
        this.a = z;
    }

    public abstract Object a(Bundle bundle, String str);

    public abstract String b();

    public boolean c() {
        return this.a;
    }

    public final Object d(Bundle bundle, String str, String str2) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        v11.e(str2, "value");
        return nl1.d(this, bundle, str, str2);
    }

    public final Object e(Bundle bundle, String str, String str2, Object obj) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        return nl1.e(this, bundle, str, str2, obj);
    }

    /* renamed from: f */
    public abstract Object l(String str);

    public Object g(String str, Object obj) {
        v11.e(str, "value");
        return l(str);
    }

    public abstract void h(Bundle bundle, String str, Object obj);

    public String i(Object obj) {
        return String.valueOf(obj);
    }

    public boolean j(Object obj, Object obj2) {
        return v11.a(obj, obj2);
    }

    public String toString() {
        return b();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class g extends ml1 {
        private final Class t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Class cls) {
            super(true);
            v11.e(cls, "type");
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
            }
            if (!cls.isEnum()) {
                this.t = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " is an Enum. You should use EnumType instead.").toString());
        }

        @Override // defpackage.ml1
        public String b() {
            String name = this.t.getName();
            v11.d(name, "getName(...)");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof g) {
                return v11.a(this.t, ((g) obj).t);
            }
            return false;
        }

        public int hashCode() {
            return this.t.hashCode();
        }

        @Override // defpackage.ml1
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Serializable a(Bundle bundle, String str) {
            v11.e(bundle, "bundle");
            v11.e(str, "key");
            return (Serializable) bundle.get(str);
        }

        @Override // defpackage.ml1
        public Serializable l(String str) {
            v11.e(str, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        @Override // defpackage.ml1
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String str, Serializable serializable) {
            v11.e(bundle, "bundle");
            v11.e(str, "key");
            v11.e(serializable, "value");
            this.t.cast(serializable);
            bundle.putSerializable(str, serializable);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z, Class cls) {
            super(z);
            v11.e(cls, "type");
            if (Serializable.class.isAssignableFrom(cls)) {
                this.t = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
    }
}
