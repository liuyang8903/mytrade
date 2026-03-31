package net.metaquotes.channels;

import android.graphics.Bitmap;
import android.text.TextUtils;
import defpackage.cp0;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a2 {
    private final List a = new ArrayList();
    private final cp0 b;

    public a2(cp0 cp0Var) {
        this.b = cp0Var;
    }

    public void a(z1 z1Var) {
        try {
            synchronized (this.a) {
                for (int i = 0; i < this.a.size(); i++) {
                    try {
                        z1 z1Var2 = (z1) this.a.get(i);
                        if (z1Var2 != null) {
                            byte[] bArr = z1Var2.c;
                            if (bArr != null && Arrays.equals(bArr, z1Var.c)) {
                                z1Var2.a = z1Var.a;
                                z1Var2.d = z1Var.d;
                                return;
                            }
                            if (!TextUtils.isEmpty(z1Var2.b) && z1Var2.b.equals(z1Var.b)) {
                                z1Var2.a = z1Var.a;
                                z1Var2.d = z1Var.d;
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.a.add(z1Var);
            }
        } catch (Exception unused) {
        }
    }

    public boolean b(String str, byte[] bArr, Bitmap bitmap) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.c());
        if (TextUtils.isEmpty(str)) {
            synchronized (this.a) {
                z1 z1Var = new z1();
                z1Var.a = bitmap;
                z1Var.b = str;
                z1Var.c = bArr;
                a(z1Var);
            }
            return true;
        }
        try {
            sb.append((CharSequence) str, Math.max(str.lastIndexOf(47) + 1, 0), str.length());
            z1 z1Var2 = new z1();
            z1Var2.a = bitmap;
            z1Var2.b = str;
            z1Var2.c = bArr;
            a(z1Var2);
            if (!TextUtils.isEmpty(str) && bitmap != null) {
                FileOutputStream fileOutputStream = new FileOutputStream(sb.toString());
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.close();
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void c() {
        synchronized (this.a) {
            this.a.clear();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0032, code lost:
    
        if (java.util.Arrays.equals(r8, r3.c) == false) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043 A[Catch: all -> 0x0028, DONT_GENERATE, TryCatch #0 {all -> 0x0028, blocks: (B:5:0x0005, B:7:0x000e, B:11:0x003d, B:12:0x0019, B:14:0x001f, B:18:0x0034, B:20:0x0038, B:22:0x0043, B:25:0x0045, B:27:0x004b, B:29:0x0079, B:31:0x0083, B:32:0x0091, B:34:0x0093, B:36:0x003b, B:39:0x002c), top: B:4:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045 A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:5:0x0005, B:7:0x000e, B:11:0x003d, B:12:0x0019, B:14:0x001f, B:18:0x0034, B:20:0x0038, B:22:0x0043, B:25:0x0045, B:27:0x004b, B:29:0x0079, B:31:0x0083, B:32:0x0091, B:34:0x0093, B:36:0x003b, B:39:0x002c), top: B:4:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public net.metaquotes.channels.z1 d(java.lang.String r7, byte[] r8, boolean r9) {
        /*
            r6 = this;
            java.util.List r0 = r6.a
            monitor-enter(r0)
            r1 = 0
            r2 = r1
        L5:
            java.util.List r3 = r6.a     // Catch: java.lang.Throwable -> L28
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L28
            r4 = 0
            if (r2 >= r3) goto L40
            java.util.List r3 = r6.a     // Catch: java.lang.Throwable -> L28
            java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Throwable -> L28
            net.metaquotes.channels.z1 r3 = (net.metaquotes.channels.z1) r3     // Catch: java.lang.Throwable -> L28
            if (r3 != 0) goto L19
            goto L3d
        L19:
            boolean r5 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L28
            if (r5 != 0) goto L2a
            java.lang.String r5 = r3.b     // Catch: java.lang.Throwable -> L28
            boolean r5 = android.text.TextUtils.equals(r5, r7)     // Catch: java.lang.Throwable -> L28
            if (r5 != 0) goto L34
            goto L2a
        L28:
            r7 = move-exception
            goto L95
        L2a:
            if (r8 == 0) goto L3d
            byte[] r5 = r3.c     // Catch: java.lang.Throwable -> L28
            boolean r5 = java.util.Arrays.equals(r8, r5)     // Catch: java.lang.Throwable -> L28
            if (r5 == 0) goto L3d
        L34:
            boolean r2 = r3.d     // Catch: java.lang.Throwable -> L28
            if (r2 == 0) goto L3b
            android.graphics.Bitmap r2 = r3.a     // Catch: java.lang.Throwable -> L28
            goto L41
        L3b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return r3
        L3d:
            int r2 = r2 + 1
            goto L5
        L40:
            r2 = r4
        L41:
            if (r9 != 0) goto L45
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return r4
        L45:
            boolean r9 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L28
            if (r9 != 0) goto L93
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L28
            r9.<init>()     // Catch: java.lang.Throwable -> L28
            cp0 r3 = r6.b     // Catch: java.lang.Throwable -> L28
            java.lang.String r3 = r3.c()     // Catch: java.lang.Throwable -> L28
            r9.append(r3)     // Catch: java.lang.Throwable -> L28
            r3 = 47
            int r3 = r7.lastIndexOf(r3)     // Catch: java.lang.Throwable -> L28
            int r1 = java.lang.Math.max(r3, r1)     // Catch: java.lang.Throwable -> L28
            int r3 = r7.length()     // Catch: java.lang.Throwable -> L28
            r9.append(r7, r1, r3)     // Catch: java.lang.Throwable -> L28
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L28
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L28
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L28
            boolean r9 = r1.exists()     // Catch: java.lang.Throwable -> L28
            if (r9 == 0) goto L81
            java.lang.String r9 = r1.getPath()     // Catch: java.lang.Throwable -> L28
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeFile(r9)     // Catch: java.lang.Throwable -> L28
        L81:
            if (r2 == 0) goto L93
            net.metaquotes.channels.z1 r9 = new net.metaquotes.channels.z1     // Catch: java.lang.Throwable -> L28
            r9.<init>()     // Catch: java.lang.Throwable -> L28
            r9.a = r2     // Catch: java.lang.Throwable -> L28
            r9.b = r7     // Catch: java.lang.Throwable -> L28
            r9.c = r8     // Catch: java.lang.Throwable -> L28
            r6.a(r9)     // Catch: java.lang.Throwable -> L28
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return r9
        L93:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return r4
        L95:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.channels.a2.d(java.lang.String, byte[], boolean):net.metaquotes.channels.z1");
    }
}
