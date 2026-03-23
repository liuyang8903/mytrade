package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import defpackage.kw1;
import defpackage.z72;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
            int size2 = ((ArrayList) kw1.l(zalVar.o)).size();
            for (int i3 = 0; i3 < size2; i3++) {
                zam zamVar = (zam) zalVar.o.get(i3);
                hashMap2.put(zamVar.n, zamVar.o);
            }
            hashMap.put(str2, hashMap2);
        }
        this.n = hashMap;
        this.o = (String) kw1.l(str);
        g0();
    }

    public final String c0() {
        return this.o;
    }

    public final Map d0(String str) {
        return (Map) this.n.get(str);
    }

    public final void g0() {
        Iterator it = this.n.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) this.n.get((String) it.next());
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse.Field) map.get((String) it2.next())).q0(this);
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
        int a = z72.a(parcel);
        z72.l(parcel, 1, this.m);
        ArrayList arrayList = new ArrayList();
        for (String str : this.n.keySet()) {
            arrayList.add(new zal(str, (Map) this.n.get(str)));
        }
        z72.x(parcel, 2, arrayList, false);
        z72.t(parcel, 3, this.o, false);
        z72.b(parcel, a);
    }
}
