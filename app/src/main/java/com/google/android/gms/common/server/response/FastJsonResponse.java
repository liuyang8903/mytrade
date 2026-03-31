package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.converter.zaa;
import defpackage.jh1;
import defpackage.pi2;
import defpackage.r81;
import defpackage.rx1;
import defpackage.x42;
import defpackage.zb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class FastJsonResponse {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        Object B(Object obj);
    }

    protected static final Object f(Field field, Object obj) {
        return field.w != null ? field.v0(obj) : obj;
    }

    private static final void g(StringBuilder sb, Field field, Object obj) {
        int i = field.n;
        if (i == 11) {
            Class cls = field.t;
            x42.l(cls);
            sb.append(((FastJsonResponse) cls.cast(obj)).toString());
        } else {
            if (i != 7) {
                sb.append(obj);
                return;
            }
            sb.append("\"");
            sb.append(r81.a((String) obj));
            sb.append("\"");
        }
    }

    public abstract Map a();

    protected Object b(Field field) {
        String str = field.r;
        if (field.t == null) {
            return c(str);
        }
        x42.r(c(str) == null, "Concrete field shouldn't be value object: %s", field.r);
        try {
            return getClass().getMethod("get" + Character.toUpperCase(str.charAt(0)) + str.substring(1), null).invoke(this, null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    protected abstract Object c(String str);

    protected boolean d(Field field) {
        if (field.p != 11) {
            return e(field.r);
        }
        if (field.q) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    protected abstract boolean e(String str);

    public String toString() {
        Map a2 = a();
        StringBuilder sb = new StringBuilder(100);
        for (String str : a2.keySet()) {
            Field field = (Field) a2.get(str);
            if (d(field)) {
                Object f = f(field, b(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (f != null) {
                    switch (field.p) {
                        case 8:
                            sb.append("\"");
                            sb.append(zb.a((byte[]) f));
                            sb.append("\"");
                            break;
                        case 9:
                            sb.append("\"");
                            sb.append(zb.b((byte[]) f));
                            sb.append("\"");
                            break;
                        case 10:
                            jh1.a(sb, (HashMap) f);
                            break;
                        default:
                            if (field.o) {
                                ArrayList arrayList = (ArrayList) f;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    if (i > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i);
                                    if (obj != null) {
                                        g(sb, field, obj);
                                    }
                                }
                                sb.append("]");
                                break;
                            } else {
                                g(sb, field, f);
                                break;
                            }
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final com.google.android.gms.common.server.response.a CREATOR = new com.google.android.gms.common.server.response.a();
        private final int m;
        protected final int n;
        protected final boolean o;
        protected final int p;
        protected final boolean q;
        protected final String r;
        protected final int s;
        protected final Class t;
        protected final String u;
        private zan v;
        private final a w;

        Field(int i, int i2, boolean z, int i3, boolean z2, String str, int i4, String str2, zaa zaaVar) {
            this.m = i;
            this.n = i2;
            this.o = z;
            this.p = i3;
            this.q = z2;
            this.r = str;
            this.s = i4;
            if (str2 == null) {
                this.t = null;
                this.u = null;
            } else {
                this.t = SafeParcelResponse.class;
                this.u = str2;
            }
            if (zaaVar == null) {
                this.w = null;
            } else {
                this.w = zaaVar.n0();
            }
        }

        public static Field m0(String str, int i) {
            return new Field(8, false, 8, false, str, i, null, null);
        }

        public static Field n0(String str, int i, Class cls) {
            return new Field(11, false, 11, false, str, i, cls, null);
        }

        public static Field o0(String str, int i, Class cls) {
            return new Field(11, true, 11, true, str, i, cls, null);
        }

        public static Field p0(String str, int i) {
            return new Field(0, false, 0, false, str, i, null, null);
        }

        public static Field q0(String str, int i) {
            return new Field(7, false, 7, false, str, i, null, null);
        }

        public static Field r0(String str, int i) {
            return new Field(7, true, 7, true, str, i, null, null);
        }

        public int s0() {
            return this.s;
        }

        final zaa t0() {
            a aVar = this.w;
            if (aVar == null) {
                return null;
            }
            return zaa.m0(aVar);
        }

        public final String toString() {
            rx1.a a = rx1.c(this).a("versionCode", Integer.valueOf(this.m)).a("typeIn", Integer.valueOf(this.n)).a("typeInArray", Boolean.valueOf(this.o)).a("typeOut", Integer.valueOf(this.p)).a("typeOutArray", Boolean.valueOf(this.q)).a("outputFieldName", this.r).a("safeParcelFieldId", Integer.valueOf(this.s)).a("concreteTypeName", w0());
            Class cls = this.t;
            if (cls != null) {
                a.a("concreteType.class", cls.getCanonicalName());
            }
            a aVar = this.w;
            if (aVar != null) {
                a.a("converterName", aVar.getClass().getCanonicalName());
            }
            return a.toString();
        }

        public final Object v0(Object obj) {
            x42.l(this.w);
            return this.w.B(obj);
        }

        final String w0() {
            String str = this.u;
            if (str == null) {
                return null;
            }
            return str;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int i2 = this.m;
            int a = pi2.a(parcel);
            pi2.l(parcel, 1, i2);
            pi2.l(parcel, 2, this.n);
            pi2.c(parcel, 3, this.o);
            pi2.l(parcel, 4, this.p);
            pi2.c(parcel, 5, this.q);
            pi2.t(parcel, 6, this.r, false);
            pi2.l(parcel, 7, s0());
            pi2.t(parcel, 8, w0(), false);
            pi2.r(parcel, 9, t0(), i, false);
            pi2.b(parcel, a);
        }

        public final Map x0() {
            x42.l(this.u);
            x42.l(this.v);
            return (Map) x42.l(this.v.n0(this.u));
        }

        public final void y0(zan zanVar) {
            this.v = zanVar;
        }

        public final boolean z0() {
            return this.w != null;
        }

        protected Field(int i, boolean z, int i2, boolean z2, String str, int i3, Class cls, a aVar) {
            this.m = 1;
            this.n = i;
            this.o = z;
            this.p = i2;
            this.q = z2;
            this.r = str;
            this.s = i3;
            this.t = cls;
            if (cls == null) {
                this.u = null;
            } else {
                this.u = cls.getCanonicalName();
            }
            this.w = aVar;
        }
    }
}
