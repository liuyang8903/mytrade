package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class um1 {
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056 A[ADDED_TO_REGION, REMOVE, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(android.content.Context r6) {
        /*
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "connectivity"
            java.lang.Object r1 = r6.getSystemService(r1)
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
            if (r1 != 0) goto Lf
            return r0
        Lf:
            java.lang.String r2 = "phone"
            java.lang.Object r2 = r6.getSystemService(r2)
            android.telephony.TelephonyManager r2 = (android.telephony.TelephonyManager) r2
            r3 = 1
            if (r2 == 0) goto L48
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 23
            if (r4 < r5) goto L3b
            android.net.NetworkInfo r6 = r1.getActiveNetworkInfo()
            if (r6 == 0) goto L3a
            boolean r1 = r6.isConnected()
            if (r1 != 0) goto L2d
            goto L3a
        L2d:
            int r1 = r6.getType()
            if (r1 == r3) goto L38
            int r6 = r6.getSubtype()
            goto L49
        L38:
            r6 = 4
            return r6
        L3a:
            return r0
        L3b:
            java.lang.String r1 = "android.permission.READ_PHONE_STATE"
            int r6 = defpackage.c70.a(r6, r1)
            if (r6 != 0) goto L48
            int r6 = r2.getNetworkType()
            goto L49
        L48:
            r6 = 0
        L49:
            r1 = 20
            if (r6 == r1) goto L56
            switch(r6) {
                case 1: goto L55;
                case 2: goto L55;
                case 3: goto L53;
                case 4: goto L55;
                case 5: goto L53;
                case 6: goto L53;
                case 7: goto L55;
                case 8: goto L53;
                case 9: goto L53;
                case 10: goto L53;
                case 11: goto L55;
                case 12: goto L53;
                case 13: goto L51;
                case 14: goto L53;
                case 15: goto L53;
                default: goto L50;
            }
        L50:
            return r0
        L51:
            r6 = 3
            return r6
        L53:
            r6 = 2
            return r6
        L55:
            return r3
        L56:
            r6 = 5
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.um1.a(android.content.Context):int");
    }
}
