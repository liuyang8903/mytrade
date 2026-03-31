package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import defpackage.be4;
import defpackage.nr3;
import defpackage.qx1;
import defpackage.u11;
import defpackage.x42;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class n extends be4 {
    private final int e;

    protected n(byte[] bArr) {
        x42.a(bArr.length == 25);
        this.e = Arrays.hashCode(bArr);
    }

    protected static byte[] h(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    abstract byte[] V();

    @Override // defpackage.nr3
    public final int c() {
        return this.e;
    }

    @Override // defpackage.nr3
    public final u11 d() {
        return qx1.V(V());
    }

    public final boolean equals(Object obj) {
        u11 d;
        if (obj != null && (obj instanceof nr3)) {
            try {
                nr3 nr3Var = (nr3) obj;
                if (nr3Var.c() == this.e && (d = nr3Var.d()) != null) {
                    return Arrays.equals(V(), (byte[]) qx1.h(d));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e;
    }
}
