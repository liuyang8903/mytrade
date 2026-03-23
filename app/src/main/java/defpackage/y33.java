package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.WorkSource;
import android.util.Log;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class y33 {
    private static final int a;
    private static final Method b;
    private static final Method c;
    private static final Method d;
    private static final Method e;
    private static final Method f;
    private static final Method g;
    private static final Method h;
    private static final Method i;
    private static Boolean j;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r1 = "add"
            java.lang.Class r2 = java.lang.Integer.TYPE
            java.lang.Class<android.os.WorkSource> r3 = android.os.WorkSource.class
            int r4 = android.os.Process.myUid()
            defpackage.y33.a = r4
            r4 = 0
            r5 = 1
            r6 = 0
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch: java.lang.Exception -> L1a
            r7[r4] = r2     // Catch: java.lang.Exception -> L1a
            java.lang.reflect.Method r7 = r3.getMethod(r1, r7)     // Catch: java.lang.Exception -> L1a
            goto L1b
        L1a:
            r7 = r6
        L1b:
            defpackage.y33.b = r7
            r7 = 2
            java.lang.Class[] r8 = new java.lang.Class[r7]     // Catch: java.lang.Exception -> L29
            r8[r4] = r2     // Catch: java.lang.Exception -> L29
            r8[r5] = r0     // Catch: java.lang.Exception -> L29
            java.lang.reflect.Method r1 = r3.getMethod(r1, r8)     // Catch: java.lang.Exception -> L29
            goto L2a
        L29:
            r1 = r6
        L2a:
            defpackage.y33.c = r1
            java.lang.String r1 = "size"
            java.lang.reflect.Method r1 = r3.getMethod(r1, r6)     // Catch: java.lang.Exception -> L33
            goto L34
        L33:
            r1 = r6
        L34:
            defpackage.y33.d = r1
            java.lang.String r1 = "get"
            java.lang.Class[] r8 = new java.lang.Class[r5]     // Catch: java.lang.Exception -> L41
            r8[r4] = r2     // Catch: java.lang.Exception -> L41
            java.lang.reflect.Method r1 = r3.getMethod(r1, r8)     // Catch: java.lang.Exception -> L41
            goto L42
        L41:
            r1 = r6
        L42:
            defpackage.y33.e = r1
            java.lang.String r1 = "getName"
            java.lang.Class[] r8 = new java.lang.Class[r5]     // Catch: java.lang.Exception -> L4f
            r8[r4] = r2     // Catch: java.lang.Exception -> L4f
            java.lang.reflect.Method r1 = r3.getMethod(r1, r8)     // Catch: java.lang.Exception -> L4f
            goto L51
        L4f:
            r1 = r6
        L51:
            defpackage.y33.f = r1
            boolean r1 = defpackage.lu1.f()
            java.lang.String r8 = "WorkSourceUtil"
            if (r1 == 0) goto L68
            java.lang.String r1 = "createWorkChain"
            java.lang.reflect.Method r1 = r3.getMethod(r1, r6)     // Catch: java.lang.Exception -> L62
            goto L69
        L62:
            r1 = move-exception
            java.lang.String r9 = "Missing WorkChain API createWorkChain"
            android.util.Log.w(r8, r9, r1)
        L68:
            r1 = r6
        L69:
            defpackage.y33.g = r1
            boolean r1 = defpackage.lu1.f()
            if (r1 == 0) goto L8a
            java.lang.String r1 = "android.os.WorkSource$WorkChain"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> L84
            java.lang.String r9 = "addNode"
            java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch: java.lang.Exception -> L84
            r7[r4] = r2     // Catch: java.lang.Exception -> L84
            r7[r5] = r0     // Catch: java.lang.Exception -> L84
            java.lang.reflect.Method r0 = r1.getMethod(r9, r7)     // Catch: java.lang.Exception -> L84
            goto L8b
        L84:
            r0 = move-exception
            java.lang.String r1 = "Missing WorkChain class"
            android.util.Log.w(r8, r1, r0)
        L8a:
            r0 = r6
        L8b:
            defpackage.y33.h = r0
            boolean r0 = defpackage.lu1.f()
            if (r0 == 0) goto L9d
            java.lang.String r0 = "isEmpty"
            java.lang.reflect.Method r0 = r3.getMethod(r0, r6)     // Catch: java.lang.Exception -> L9d
            r0.setAccessible(r5)     // Catch: java.lang.Exception -> L9e
            goto L9e
        L9d:
            r0 = r6
        L9e:
            defpackage.y33.i = r0
            defpackage.y33.j = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y33.<clinit>():void");
    }

    public static void a(WorkSource workSource, int i2, String str) {
        Method method = c;
        if (method != null) {
            if (str == null) {
                str = "";
            }
            try {
                method.invoke(workSource, Integer.valueOf(i2), str);
                return;
            } catch (Exception e2) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
                return;
            }
        }
        Method method2 = b;
        if (method2 != null) {
            try {
                method2.invoke(workSource, Integer.valueOf(i2));
            } catch (Exception e3) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e3);
            }
        }
    }

    public static WorkSource b(Context context, String str) {
        if (context != null && context.getPackageManager() != null && str != null) {
            try {
                ApplicationInfo c2 = g53.a(context).c(str, 0);
                if (c2 == null) {
                    Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(str));
                    return null;
                }
                int i2 = c2.uid;
                WorkSource workSource = new WorkSource();
                a(workSource, i2, str);
                return workSource;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("WorkSourceUtil", "Could not find package: ".concat(str));
            }
        }
        return null;
    }

    public static synchronized boolean c(Context context) {
        synchronized (y33.class) {
            Boolean bool = j;
            if (bool != null) {
                return bool.booleanValue();
            }
            if (context == null) {
                return false;
            }
            boolean z = c70.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
            j = Boolean.valueOf(z);
            return z;
        }
    }
}
