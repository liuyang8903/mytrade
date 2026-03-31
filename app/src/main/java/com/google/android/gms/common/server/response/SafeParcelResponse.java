package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.server.response.FastJsonResponse;
import defpackage.e8;
import defpackage.jh1;
import defpackage.oi2;
import defpackage.pi2;
import defpackage.r81;
import defpackage.x42;
import defpackage.zb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new e();
    private final int m;
    private final Parcel n;
    private final int o = 2;
    private final zan p;
    private final String q;
    private int r;
    private int s;

    SafeParcelResponse(int i, Parcel parcel, zan zanVar) {
        this.m = i;
        this.n = (Parcel) x42.l(parcel);
        this.p = zanVar;
        this.q = zanVar == null ? null : zanVar.m0();
        this.r = 2;
    }

    private final void i(StringBuilder sb, Map map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse.Field) entry.getValue()).s0(), entry);
        }
        sb.append('{');
        int L = oi2.L(parcel);
        boolean z = false;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(oi2.v(C));
            if (entry2 != null) {
                if (z) {
                    sb.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (field.z0()) {
                    int i = field.p;
                    switch (i) {
                        case 0:
                            k(sb, field, FastJsonResponse.f(field, Integer.valueOf(oi2.E(parcel, C))));
                            break;
                        case 1:
                            k(sb, field, FastJsonResponse.f(field, oi2.c(parcel, C)));
                            break;
                        case 2:
                            k(sb, field, FastJsonResponse.f(field, Long.valueOf(oi2.G(parcel, C))));
                            break;
                        case 3:
                            k(sb, field, FastJsonResponse.f(field, Float.valueOf(oi2.A(parcel, C))));
                            break;
                        case 4:
                            k(sb, field, FastJsonResponse.f(field, Double.valueOf(oi2.y(parcel, C))));
                            break;
                        case 5:
                            k(sb, field, FastJsonResponse.f(field, oi2.a(parcel, C)));
                            break;
                        case 6:
                            k(sb, field, FastJsonResponse.f(field, Boolean.valueOf(oi2.w(parcel, C))));
                            break;
                        case 7:
                            k(sb, field, FastJsonResponse.f(field, oi2.p(parcel, C)));
                            break;
                        case 8:
                        case 9:
                            k(sb, field, FastJsonResponse.f(field, oi2.g(parcel, C)));
                            break;
                        case 10:
                            Bundle f = oi2.f(parcel, C);
                            HashMap hashMap = new HashMap();
                            for (String str2 : f.keySet()) {
                                hashMap.put(str2, (String) x42.l(f.getString(str2)));
                            }
                            k(sb, field, FastJsonResponse.f(field, hashMap));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            throw new IllegalArgumentException("Unknown field out type = " + i);
                    }
                } else if (field.q) {
                    sb.append("[");
                    switch (field.p) {
                        case 0:
                            e8.f(sb, oi2.k(parcel, C));
                            break;
                        case 1:
                            e8.h(sb, oi2.d(parcel, C));
                            break;
                        case 2:
                            e8.g(sb, oi2.l(parcel, C));
                            break;
                        case 3:
                            e8.e(sb, oi2.j(parcel, C));
                            break;
                        case 4:
                            e8.d(sb, oi2.i(parcel, C));
                            break;
                        case 5:
                            e8.h(sb, oi2.b(parcel, C));
                            break;
                        case 6:
                            e8.i(sb, oi2.e(parcel, C));
                            break;
                        case 7:
                            e8.j(sb, oi2.q(parcel, C));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            Parcel[] n = oi2.n(parcel, C);
                            int length = n.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                if (i2 > 0) {
                                    sb.append(",");
                                }
                                n[i2].setDataPosition(0);
                                i(sb, field.x0(), n[i2]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb.append("]");
                } else {
                    switch (field.p) {
                        case 0:
                            sb.append(oi2.E(parcel, C));
                            break;
                        case 1:
                            sb.append(oi2.c(parcel, C));
                            break;
                        case 2:
                            sb.append(oi2.G(parcel, C));
                            break;
                        case 3:
                            sb.append(oi2.A(parcel, C));
                            break;
                        case 4:
                            sb.append(oi2.y(parcel, C));
                            break;
                        case 5:
                            sb.append(oi2.a(parcel, C));
                            break;
                        case 6:
                            sb.append(oi2.w(parcel, C));
                            break;
                        case 7:
                            String p = oi2.p(parcel, C);
                            sb.append("\"");
                            sb.append(r81.a(p));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] g = oi2.g(parcel, C);
                            sb.append("\"");
                            sb.append(zb.a(g));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] g2 = oi2.g(parcel, C);
                            sb.append("\"");
                            sb.append(zb.b(g2));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle f2 = oi2.f(parcel, C);
                            Set<String> keySet = f2.keySet();
                            sb.append("{");
                            boolean z2 = true;
                            for (String str3 : keySet) {
                                if (!z2) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(str3);
                                sb.append("\":\"");
                                sb.append(r81.a(f2.getString(str3)));
                                sb.append("\"");
                                z2 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            Parcel m = oi2.m(parcel, C);
                            m.setDataPosition(0);
                            i(sb, field.x0(), m);
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out");
                    }
                }
                z = true;
            }
        }
        if (parcel.dataPosition() == L) {
            sb.append('}');
            return;
        }
        throw new oi2.a("Overread allowed size end=" + L, parcel);
    }

    private static final void j(StringBuilder sb, int i, Object obj) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                sb.append(r81.a(x42.l(obj).toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(zb.a((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(zb.b((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                jh1.a(sb, (HashMap) x42.l(obj));
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException("Unknown type = " + i);
        }
    }

    private static final void k(StringBuilder sb, FastJsonResponse.Field field, Object obj) {
        if (!field.o) {
            j(sb, field.n, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                sb.append(",");
            }
            j(sb, field.n, arrayList.get(i));
        }
        sb.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map a() {
        zan zanVar = this.p;
        if (zanVar == null) {
            return null;
        }
        return zanVar.n0((String) x42.l(this.q));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final Object c(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean e(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final Parcel h() {
        int i = this.r;
        if (i == 0) {
            int a = pi2.a(this.n);
            this.s = a;
            pi2.b(this.n, a);
            this.r = 2;
        } else if (i == 1) {
            pi2.b(this.n, this.s);
            this.r = 2;
        }
        return this.n;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final String toString() {
        x42.m(this.p, "Cannot convert to JSON on client side.");
        Parcel h = h();
        h.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        i(sb, (Map) x42.l(this.p.n0((String) x42.l(this.q))), h);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, i2);
        pi2.q(parcel, 2, h(), false);
        int i3 = this.o;
        pi2.r(parcel, 3, i3 != 0 ? i3 != 1 ? this.p : this.p : null, i, false);
        pi2.b(parcel, a);
    }
}
