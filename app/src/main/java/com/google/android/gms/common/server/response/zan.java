package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import defpackage.pi2;
import defpackage.x42;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new c();
    final int m;
    private final HashMap n;
    private final String o;

    zan(int i, ArrayList arrayList, String str) {
        this.m = i;
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zal zalVar = (zal) arrayList.get(i2);
            String str2 = zalVar.n;
            HashMap hashMap2 = new HashMap();
            int size2 = ((ArrayList) x42.l(zalVar.o)).size();
            for (int i3 = 0; i3 < size2; i3++) {
                zam zamVar = (zam) zalVar.o.get(i3);
                hashMap2.put(zamVar.n, zamVar.o);
            }
            hashMap.put(str2, hashMap2);
        }
        this.n = hashMap;
        this.o = (String) x42.l(str);
        o0();
    }

    public final String m0() {
        return this.o;
    }

    public final Map n0(String str) {
        return (Map) this.n.get(str);
    }

    public final void o0() {
        Iterator it = this.n.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) this.n.get((String) it.next());
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse.Field) map.get((String) it2.next())).y0(this);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.n.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map map = (Map) this.n.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, this.m);
        ArrayList arrayList = new ArrayList();
        for (String str : this.n.keySet()) {
            arrayList.add(new zal(str, (Map) this.n.get(str)));
        }
        pi2.x(parcel, 2, arrayList, false);
        pi2.t(parcel, 3, this.o, false);
        pi2.b(parcel, a);
    }
}
