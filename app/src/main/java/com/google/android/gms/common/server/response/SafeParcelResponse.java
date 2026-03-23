package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.server.response.FastJsonResponse;
import defpackage.bc1;
import defpackage.h8;
import defpackage.kw1;
import defpackage.vb;
import defpackage.x31;
import defpackage.y72;
import defpackage.z72;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        this.n = (Parcel) kw1.l(parcel);
        this.p = zanVar;
        this.q = zanVar == null ? null : zanVar.c0();
        this.r = 2;
    }

    private final void j(StringBuilder sb, Map map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse.Field) entry.getValue()).k0(), entry);
        }
        sb.append('{');
        int L = y72.L(parcel);
        boolean z = false;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(y72.v(C));
            if (entry2 != null) {
                if (z) {
                    sb.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (field.r0()) {
                    int i = field.p;
                    switch (i) {
                        case 0:
                            l(sb, field, FastJsonResponse.g(field, Integer.valueOf(y72.E(parcel, C))));
                            break;
                        case 1:
                            l(sb, field, FastJsonResponse.g(field, y72.c(parcel, C)));
                            break;
                        case 2:
                            l(sb, field, FastJsonResponse.g(field, Long.valueOf(y72.G(parcel, C))));
                            break;
                        case 3:
                            l(sb, field, FastJsonResponse.g(field, Float.valueOf(y72.A(parcel, C))));
                            break;
                        case 4:
                            l(sb, field, FastJsonResponse.g(field, Double.valueOf(y72.y(parcel, C))));
                            break;
                        case 5:
                            l(sb, field, FastJsonResponse.g(field, y72.a(parcel, C)));
                            break;
                        case 6:
                            l(sb, field, FastJsonResponse.g(field, Boolean.valueOf(y72.w(parcel, C))));
                            break;
                        case 7:
                            l(sb, field, FastJsonResponse.g(field, y72.p(parcel, C)));
                            break;
                        case 8:
                        case 9:
                            l(sb, field, FastJsonResponse.g(field, y72.g(parcel, C)));
                            break;
                        case 10:
                            Bundle f = y72.f(parcel, C);
                            HashMap hashMap = new HashMap();
                            for (String str2 : f.keySet()) {
                                hashMap.put(str2, (String) kw1.l(f.getString(str2)));
                            }
                            l(sb, field, FastJsonResponse.g(field, hashMap));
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
                            h8.f(sb, y72.k(parcel, C));
                            break;
                        case 1:
                            h8.h(sb, y72.d(parcel, C));
                            break;
                        case 2:
                            h8.g(sb, y72.l(parcel, C));
                            break;
                        case 3:
                            h8.e(sb, y72.j(parcel, C));
                            break;
                        case 4:
                            h8.d(sb, y72.i(parcel, C));
                            break;
                        case 5:
                            h8.h(sb, y72.b(parcel, C));
                            break;
                        case 6:
                            h8.i(sb, y72.e(parcel, C));
                            break;
                        case 7:
                            h8.j(sb, y72.q(parcel, C));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            Parcel[] n = y72.n(parcel, C);
                            int length = n.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                if (i2 > 0) {
                                    sb.append(",");
                                }
                                n[i2].setDataPosition(0);
                                j(sb, field.p0(), n[i2]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb.append("]");
                } else {
                    switch (field.p) {
                        case 0:
                            sb.append(y72.E(parcel, C));
                            break;
                        case 1:
                            sb.append(y72.c(parcel, C));
                            break;
                        case 2:
                            sb.append(y72.G(parcel, C));
                            break;
                        case 3:
                            sb.append(y72.A(parcel, C));
                            break;
                        case 4:
                            sb.append(y72.y(parcel, C));
                            break;
                        case 5:
                            sb.append(y72.a(parcel, C));
                            break;
                        case 6:
                            sb.append(y72.w(parcel, C));
                            break;
                        case 7:
                            String p = y72.p(parcel, C);
                            sb.append("\"");
                            sb.append(x31.a(p));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] g = y72.g(parcel, C);
                            sb.append("\"");
                            sb.append(vb.a(g));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] g2 = y72.g(parcel, C);
                            sb.append("\"");
                            sb.append(vb.b(g2));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle f2 = y72.f(parcel, C);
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
                                sb.append(x31.a(f2.getString(str3)));
                                sb.append("\"");
                                z2 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            Parcel m = y72.m(parcel, C);
                            m.setDataPosition(0);
                            j(sb, field.p0(), m);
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
        throw new y72.a("Overread allowed size end=" + L, parcel);
    }

    private static final void k(StringBuilder sb, int i, Object obj) {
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
                sb.append(x31.a(kw1.l(obj).toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(vb.a((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(vb.b((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                bc1.a(sb, (HashMap) kw1.l(obj));
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException("Unknown type = " + i);
        }
    }

    private static final void l(StringBuilder sb, FastJsonResponse.Field field, Object obj) {
        if (!field.o) {
            k(sb, field.n, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                sb.append(",");
            }
            k(sb, field.n, arrayList.get(i));
        }
        sb.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map a() {
        zan zanVar = this.p;
        if (zanVar == null) {
            return null;
        }
        return zanVar.d0((String) kw1.l(this.q));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final Object c(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean f(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final Parcel i() {
        int i = this.r;
        if (i == 0) {
            int a = z72.a(this.n);
            this.s = a;
            z72.b(this.n, a);
            this.r = 2;
        } else if (i == 1) {
            z72.b(this.n, this.s);
            this.r = 2;
        }
        return this.n;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final String toString() {
        kw1.m(this.p, "Cannot convert to JSON on client side.");
        Parcel i = i();
        i.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        j(sb, (Map) kw1.l(this.p.d0((String) kw1.l(this.q))), i);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a = z72.a(parcel);
        z72.l(parcel, 1, i2);
        z72.q(parcel, 2, i(), false);
        int i3 = this.o;
        z72.r(parcel, 3, i3 != 0 ? i3 != 1 ? this.p : this.p : null, i, false);
        z72.b(parcel, a);
    }
}
