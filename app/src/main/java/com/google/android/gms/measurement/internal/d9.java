package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import defpackage.b24;
import defpackage.bc4;
import defpackage.il3;
import defpackage.j10;
import defpackage.k14;
import defpackage.k24;
import defpackage.l14;
import defpackage.l24;
import defpackage.o14;
import defpackage.pa4;
import defpackage.q14;
import defpackage.t04;
import defpackage.ts3;
import defpackage.v74;
import defpackage.x42;
import defpackage.xs3;
import defpackage.yb4;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class d9 implements i5 {
    private static volatile d9 F;
    private final Map A;
    private final Map B;
    private r6 C;
    private String D;
    private final h4 a;
    private final o3 b;
    private k c;
    private q3 d;
    private r8 e;
    private b f;
    private final g9 g;
    private q6 h;
    private a8 i;
    private final u8 j;
    private a4 k;
    private final n4 l;
    private boolean n;
    long o;
    private List p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;
    private boolean u;
    private FileLock v;
    private FileChannel w;
    private List x;
    private List y;
    private long z;
    private boolean m = false;
    private final j9 E = new a9(this);

    d9(f9 f9Var, n4 n4Var) {
        x42.l(f9Var);
        this.l = n4.H(f9Var.a, null, null);
        this.z = -1L;
        this.j = new u8(this);
        g9 g9Var = new g9(this);
        g9Var.j();
        this.g = g9Var;
        o3 o3Var = new o3(this);
        o3Var.j();
        this.b = o3Var;
        h4 h4Var = new h4(this);
        h4Var.j();
        this.a = h4Var;
        this.A = new HashMap();
        this.B = new HashMap();
        a().z(new v8(this, f9Var));
    }

    static final void G(k14 k14Var, int i, String str) {
        List J = k14Var.J();
        for (int i2 = 0; i2 < J.size(); i2++) {
            if ("_err".equals(((q14) J.get(i2)).F())) {
                return;
            }
        }
        o14 D = q14.D();
        D.D("_err");
        D.C(i);
        q14 q14Var = (q14) D.r();
        o14 D2 = q14.D();
        D2.D("_ev");
        D2.E(str);
        q14 q14Var2 = (q14) D2.r();
        k14Var.z(q14Var);
        k14Var.z(q14Var2);
    }

    static final void H(k14 k14Var, String str) {
        List J = k14Var.J();
        for (int i = 0; i < J.size(); i++) {
            if (str.equals(((q14) J.get(i)).F())) {
                k14Var.B(i);
                return;
            }
        }
    }

    private final zzq I(String str) {
        k kVar = this.c;
        R(kVar);
        j5 R = kVar.R(str);
        if (R == null || TextUtils.isEmpty(R.g0())) {
            b().q().b("No app data available; dropping", str);
            return null;
        }
        Boolean J = J(R);
        if (J != null && !J.booleanValue()) {
            b().r().b("App version does not match; dropping. appId", j3.z(str));
            return null;
        }
        String i0 = R.i0();
        String g0 = R.g0();
        long L = R.L();
        String f0 = R.f0();
        long W = R.W();
        long T = R.T();
        boolean J2 = R.J();
        String h0 = R.h0();
        R.A();
        return new zzq(str, i0, g0, L, f0, W, T, (String) null, J2, false, h0, 0L, 0L, 0, R.I(), false, R.b0(), R.a0(), R.U(), R.c(), (String) null, V(str).h(), "", (String) null);
    }

    private final Boolean J(j5 j5Var) {
        try {
            if (j5Var.L() != -2147483648L) {
                if (j5Var.L() == il3.a(this.l.f()).e(j5Var.d0(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = il3.a(this.l.f()).e(j5Var.d0(), 0).versionName;
                String g0 = j5Var.g0();
                if (g0 != null && g0.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final void K() {
        a().h();
        if (this.s || this.t || this.u) {
            b().v().d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.s), Boolean.valueOf(this.t), Boolean.valueOf(this.u));
            return;
        }
        b().v().a("Stopping uploading service(s)");
        List list = this.p;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((List) x42.l(this.p)).clear();
    }

    private final void L(b24 b24Var, long j, boolean z) {
        String str = true != z ? "_lte" : "_se";
        k kVar = this.c;
        R(kVar);
        i9 X = kVar.X(b24Var.k0(), str);
        i9 i9Var = (X == null || X.e == null) ? new i9(b24Var.k0(), "auto", str, c().a(), Long.valueOf(j)) : new i9(b24Var.k0(), "auto", str, c().a(), Long.valueOf(((Long) X.e).longValue() + j));
        k24 C = l24.C();
        C.z(str);
        C.A(c().a());
        C.y(((Long) i9Var.e).longValue());
        l24 l24Var = (l24) C.r();
        int w = g9.w(b24Var, str);
        if (w >= 0) {
            b24Var.h0(w, l24Var);
        } else {
            b24Var.A0(l24Var);
        }
        if (j > 0) {
            k kVar2 = this.c;
            R(kVar2);
            kVar2.x(i9Var);
            b().v().c("Updated engagement user property. scope, value", true != z ? "lifetime" : "session-scoped", i9Var.e);
        }
    }

    private final void M() {
        long max;
        long j;
        a().h();
        g();
        if (this.o > 0) {
            long abs = 3600000 - Math.abs(c().b() - this.o);
            if (abs > 0) {
                b().v().b("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(abs));
                Z().c();
                r8 r8Var = this.e;
                R(r8Var);
                r8Var.m();
                return;
            }
            this.o = 0L;
        }
        if (!this.l.r() || !O()) {
            b().v().a("Nothing to upload or uploading impossible");
            Z().c();
            r8 r8Var2 = this.e;
            R(r8Var2);
            r8Var2.m();
            return;
        }
        long a = c().a();
        U();
        long max2 = Math.max(0L, ((Long) z2.B.a(null)).longValue());
        k kVar = this.c;
        R(kVar);
        boolean z = true;
        if (!kVar.t()) {
            k kVar2 = this.c;
            R(kVar2);
            if (!kVar2.s()) {
                z = false;
            }
        }
        if (z) {
            String u = U().u();
            if (TextUtils.isEmpty(u) || ".none.".equals(u)) {
                U();
                max = Math.max(0L, ((Long) z2.v.a(null)).longValue());
            } else {
                U();
                max = Math.max(0L, ((Long) z2.w.a(null)).longValue());
            }
        } else {
            U();
            max = Math.max(0L, ((Long) z2.u.a(null)).longValue());
        }
        long a2 = this.i.g.a();
        long a3 = this.i.h.a();
        k kVar3 = this.c;
        R(kVar3);
        long j2 = 0;
        long M = kVar3.M();
        k kVar4 = this.c;
        R(kVar4);
        boolean z2 = z;
        long max3 = Math.max(M, kVar4.N());
        if (max3 == 0) {
            j = 0;
        } else {
            long abs2 = a - Math.abs(max3 - a);
            long abs3 = Math.abs(a2 - a);
            long abs4 = a - Math.abs(a3 - a);
            long max4 = Math.max(a - abs3, abs4);
            long j3 = max2 + abs2;
            if (z2 && max4 > 0) {
                j3 = Math.min(abs2, max4) + max;
            }
            g9 g9Var = this.g;
            R(g9Var);
            j = !g9Var.M(max4, max) ? max4 + max : j3;
            if (abs4 != 0 && abs4 >= abs2) {
                int i = 0;
                while (true) {
                    U();
                    if (i >= Math.min(20, Math.max(0, ((Integer) z2.D.a(null)).intValue()))) {
                        j = 0;
                        break;
                    }
                    U();
                    j += Math.max(j2, ((Long) z2.C.a(null)).longValue()) * (1 << i);
                    if (j > abs4) {
                        break;
                    }
                    i++;
                    j2 = 0;
                }
            }
            j2 = 0;
        }
        if (j == j2) {
            b().v().a("Next upload time is 0");
            Z().c();
            r8 r8Var3 = this.e;
            R(r8Var3);
            r8Var3.m();
            return;
        }
        o3 o3Var = this.b;
        R(o3Var);
        if (!o3Var.m()) {
            b().v().a("No network");
            Z().b();
            r8 r8Var4 = this.e;
            R(r8Var4);
            r8Var4.m();
            return;
        }
        long a4 = this.i.f.a();
        U();
        long max5 = Math.max(0L, ((Long) z2.s.a(null)).longValue());
        g9 g9Var2 = this.g;
        R(g9Var2);
        if (!g9Var2.M(a4, max5)) {
            j = Math.max(j, a4 + max5);
        }
        Z().c();
        long a5 = j - c().a();
        if (a5 <= 0) {
            U();
            a5 = Math.max(0L, ((Long) z2.x.a(null)).longValue());
            this.i.g.b(c().a());
        }
        b().v().b("Upload scheduled in approximately ms", Long.valueOf(a5));
        r8 r8Var5 = this.e;
        R(r8Var5);
        r8Var5.n(a5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:382:0x0b5a, code lost:
    
        if (r9 > (com.google.android.gms.measurement.internal.g.i() + r7)) goto L373;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03ae A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0471 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04b4 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0811 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x085c A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x087f A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x08fd A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x092b A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0b4a A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0bd1 A[Catch: all -> 0x00ef, TRY_LEAVE, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0bed A[Catch: all -> 0x00ef, SQLiteException -> 0x0c05, TRY_LEAVE, TryCatch #1 {SQLiteException -> 0x0c05, blocks: (B:390:0x0bde, B:392:0x0bed), top: B:389:0x0bde, outer: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean N(java.lang.String r46, long r47) {
        /*
            Method dump skipped, instructions count: 3317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d9.N(java.lang.String, long):boolean");
    }

    private final boolean O() {
        a().h();
        g();
        k kVar = this.c;
        R(kVar);
        if (kVar.r()) {
            return true;
        }
        k kVar2 = this.c;
        R(kVar2);
        return !TextUtils.isEmpty(kVar2.Z());
    }

    private final boolean P(k14 k14Var, k14 k14Var2) {
        x42.a("_e".equals(k14Var.I()));
        R(this.g);
        q14 n = g9.n((l14) k14Var.r(), "_sc");
        String G = n == null ? null : n.G();
        R(this.g);
        q14 n2 = g9.n((l14) k14Var2.r(), "_pc");
        String G2 = n2 != null ? n2.G() : null;
        if (G2 == null || !G2.equals(G)) {
            return false;
        }
        x42.a("_e".equals(k14Var.I()));
        R(this.g);
        q14 n3 = g9.n((l14) k14Var.r(), "_et");
        if (n3 == null || !n3.U() || n3.C() <= 0) {
            return true;
        }
        long C = n3.C();
        R(this.g);
        q14 n4 = g9.n((l14) k14Var2.r(), "_et");
        if (n4 != null && n4.C() > 0) {
            C += n4.C();
        }
        R(this.g);
        g9.P(k14Var2, "_et", Long.valueOf(C));
        R(this.g);
        g9.P(k14Var, "_fr", 1L);
        return true;
    }

    private static final boolean Q(zzq zzqVar) {
        return (TextUtils.isEmpty(zzqVar.n) && TextUtils.isEmpty(zzqVar.C)) ? false : true;
    }

    private static final t8 R(t8 t8Var) {
        if (t8Var == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (t8Var.k()) {
            return t8Var;
        }
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(t8Var.getClass())));
    }

    public static d9 f0(Context context) {
        x42.l(context);
        x42.l(context.getApplicationContext());
        if (F == null) {
            synchronized (d9.class) {
                try {
                    if (F == null) {
                        F = new d9((f9) x42.l(new f9(context)), null);
                    }
                } finally {
                }
            }
        }
        return F;
    }

    static /* bridge */ /* synthetic */ void k0(d9 d9Var, f9 f9Var) {
        d9Var.a().h();
        d9Var.k = new a4(d9Var);
        k kVar = new k(d9Var);
        kVar.j();
        d9Var.c = kVar;
        d9Var.U().z((f) x42.l(d9Var.a));
        a8 a8Var = new a8(d9Var);
        a8Var.j();
        d9Var.i = a8Var;
        b bVar = new b(d9Var);
        bVar.j();
        d9Var.f = bVar;
        q6 q6Var = new q6(d9Var);
        q6Var.j();
        d9Var.h = q6Var;
        r8 r8Var = new r8(d9Var);
        r8Var.j();
        d9Var.e = r8Var;
        d9Var.d = new q3(d9Var);
        if (d9Var.q != d9Var.r) {
            d9Var.b().r().c("Not all upload components initialized", Integer.valueOf(d9Var.q), Integer.valueOf(d9Var.r));
        }
        d9Var.m = true;
    }

    final void A(String str, xs3 xs3Var) {
        a().h();
        g();
        this.A.put(str, xs3Var);
        k kVar = this.c;
        R(kVar);
        x42.l(str);
        x42.l(xs3Var);
        kVar.h();
        kVar.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", xs3Var.h());
        try {
            if (kVar.P().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                kVar.a.b().r().b("Failed to insert/update consent setting (got -1). appId", j3.z(str));
            }
        } catch (SQLiteException e) {
            kVar.a.b().r().c("Error storing consent setting. appId, error", j3.z(str), e);
        }
    }

    final void B(zzlc zzlcVar, zzq zzqVar) {
        long j;
        a().h();
        g();
        if (Q(zzqVar)) {
            if (!zzqVar.t) {
                S(zzqVar);
                return;
            }
            int n0 = h0().n0(zzlcVar.n);
            if (n0 != 0) {
                k9 h0 = h0();
                String str = zzlcVar.n;
                U();
                String r = h0.r(str, 24, true);
                String str2 = zzlcVar.n;
                h0().B(this.E, zzqVar.m, n0, "_ev", r, str2 != null ? str2.length() : 0);
                return;
            }
            int j0 = h0().j0(zzlcVar.n, zzlcVar.m0());
            if (j0 != 0) {
                k9 h02 = h0();
                String str3 = zzlcVar.n;
                U();
                String r2 = h02.r(str3, 24, true);
                Object m0 = zzlcVar.m0();
                if (m0 != null && ((m0 instanceof String) || (m0 instanceof CharSequence))) {
                    r6 = m0.toString().length();
                }
                h0().B(this.E, zzqVar.m, j0, "_ev", r2, r6);
                return;
            }
            Object p = h0().p(zzlcVar.n, zzlcVar.m0());
            if (p == null) {
                return;
            }
            if ("_sid".equals(zzlcVar.n)) {
                long j2 = zzlcVar.o;
                String str4 = zzlcVar.r;
                String str5 = (String) x42.l(zzqVar.m);
                k kVar = this.c;
                R(kVar);
                i9 X = kVar.X(str5, "_sno");
                if (X != null) {
                    Object obj = X.e;
                    if (obj instanceof Long) {
                        j = ((Long) obj).longValue();
                        B(new zzlc("_sno", j2, Long.valueOf(j + 1), str4), zzqVar);
                    }
                }
                if (X != null) {
                    b().w().b("Retrieved last session number from database does not contain a valid (long) value", X.e);
                }
                k kVar2 = this.c;
                R(kVar2);
                q V = kVar2.V(str5, "_s");
                if (V != null) {
                    j = V.c;
                    b().v().b("Backfill the session number. Last used session number", Long.valueOf(j));
                } else {
                    j = 0;
                }
                B(new zzlc("_sno", j2, Long.valueOf(j + 1), str4), zzqVar);
            }
            i9 i9Var = new i9((String) x42.l(zzqVar.m), (String) x42.l(zzlcVar.r), zzlcVar.n, zzlcVar.o, p);
            b().v().c("Setting user property", this.l.D().f(i9Var.c), p);
            k kVar3 = this.c;
            R(kVar3);
            kVar3.e0();
            try {
                if ("_id".equals(i9Var.c)) {
                    k kVar4 = this.c;
                    R(kVar4);
                    i9 X2 = kVar4.X(zzqVar.m, "_id");
                    if (X2 != null && !i9Var.e.equals(X2.e)) {
                        k kVar5 = this.c;
                        R(kVar5);
                        kVar5.m(zzqVar.m, "_lair");
                    }
                }
                S(zzqVar);
                k kVar6 = this.c;
                R(kVar6);
                boolean x = kVar6.x(i9Var);
                k kVar7 = this.c;
                R(kVar7);
                kVar7.o();
                if (!x) {
                    b().r().c("Too many unique user properties are set. Ignoring user property", this.l.D().f(i9Var.c), i9Var.e);
                    h0().B(this.E, zzqVar.m, 9, null, null, 0);
                }
                k kVar8 = this.c;
                R(kVar8);
                kVar8.f0();
            } catch (Throwable th) {
                k kVar9 = this.c;
                R(kVar9);
                kVar9.f0();
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:270:0x058b, code lost:
    
        if (r13 == null) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
    
        if (r10 == null) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0573: MOVE (r9 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:1396), block:B:281:0x0573 */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0283 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x028e A[ADDED_TO_REGION, EDGE_INSN: B:191:0x028e->B:189:0x028e BREAK  A[LOOP:4: B:161:0x01b5->B:187:0x0286], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02bf A[Catch: all -> 0x0293, TRY_ENTER, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:35:0x00bd, B:39:0x00e0, B:41:0x00f1, B:67:0x013a, B:70:0x0162, B:73:0x016a, B:82:0x02c2, B:84:0x02c8, B:86:0x02d4, B:87:0x02d8, B:89:0x02de, B:92:0x02f2, B:95:0x02fb, B:97:0x0301, B:101:0x0326, B:102:0x0316, B:105:0x0320, B:111:0x0329, B:113:0x0344, B:116:0x0354, B:118:0x0379, B:120:0x03b1, B:122:0x03b6, B:124:0x03be, B:125:0x03c1, B:127:0x03c6, B:128:0x03c9, B:130:0x03d5, B:132:0x03eb, B:135:0x03f1, B:137:0x0400, B:138:0x0412, B:140:0x0434, B:142:0x0445, B:144:0x048d, B:146:0x049f, B:147:0x04b4, B:149:0x04bf, B:150:0x04c8, B:152:0x04ad, B:153:0x050c, B:154:0x047a, B:155:0x0484, B:189:0x028e, B:203:0x0522, B:204:0x0525, B:198:0x02bf, B:251:0x0526, B:258:0x058d, B:260:0x0591, B:262:0x0597, B:264:0x05a2, B:266:0x056f, B:277:0x05ad, B:278:0x05b0), top: B:2:0x0010, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0522 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:35:0x00bd, B:39:0x00e0, B:41:0x00f1, B:67:0x013a, B:70:0x0162, B:73:0x016a, B:82:0x02c2, B:84:0x02c8, B:86:0x02d4, B:87:0x02d8, B:89:0x02de, B:92:0x02f2, B:95:0x02fb, B:97:0x0301, B:101:0x0326, B:102:0x0316, B:105:0x0320, B:111:0x0329, B:113:0x0344, B:116:0x0354, B:118:0x0379, B:120:0x03b1, B:122:0x03b6, B:124:0x03be, B:125:0x03c1, B:127:0x03c6, B:128:0x03c9, B:130:0x03d5, B:132:0x03eb, B:135:0x03f1, B:137:0x0400, B:138:0x0412, B:140:0x0434, B:142:0x0445, B:144:0x048d, B:146:0x049f, B:147:0x04b4, B:149:0x04bf, B:150:0x04c8, B:152:0x04ad, B:153:0x050c, B:154:0x047a, B:155:0x0484, B:189:0x028e, B:203:0x0522, B:204:0x0525, B:198:0x02bf, B:251:0x0526, B:258:0x058d, B:260:0x0591, B:262:0x0597, B:264:0x05a2, B:266:0x056f, B:277:0x05ad, B:278:0x05b0), top: B:2:0x0010, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0597 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:35:0x00bd, B:39:0x00e0, B:41:0x00f1, B:67:0x013a, B:70:0x0162, B:73:0x016a, B:82:0x02c2, B:84:0x02c8, B:86:0x02d4, B:87:0x02d8, B:89:0x02de, B:92:0x02f2, B:95:0x02fb, B:97:0x0301, B:101:0x0326, B:102:0x0316, B:105:0x0320, B:111:0x0329, B:113:0x0344, B:116:0x0354, B:118:0x0379, B:120:0x03b1, B:122:0x03b6, B:124:0x03be, B:125:0x03c1, B:127:0x03c6, B:128:0x03c9, B:130:0x03d5, B:132:0x03eb, B:135:0x03f1, B:137:0x0400, B:138:0x0412, B:140:0x0434, B:142:0x0445, B:144:0x048d, B:146:0x049f, B:147:0x04b4, B:149:0x04bf, B:150:0x04c8, B:152:0x04ad, B:153:0x050c, B:154:0x047a, B:155:0x0484, B:189:0x028e, B:203:0x0522, B:204:0x0525, B:198:0x02bf, B:251:0x0526, B:258:0x058d, B:260:0x0591, B:262:0x0597, B:264:0x05a2, B:266:0x056f, B:277:0x05ad, B:278:0x05b0), top: B:2:0x0010, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0136 A[Catch: all -> 0x0034, TryCatch #7 {all -> 0x0034, blocks: (B:6:0x0021, B:13:0x003e, B:18:0x0056, B:22:0x0067, B:26:0x0082, B:31:0x00b4, B:38:0x00c9, B:44:0x00f7, B:50:0x010c, B:51:0x0131, B:61:0x0136, B:62:0x0139, B:80:0x019c), top: B:4:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02c8 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:35:0x00bd, B:39:0x00e0, B:41:0x00f1, B:67:0x013a, B:70:0x0162, B:73:0x016a, B:82:0x02c2, B:84:0x02c8, B:86:0x02d4, B:87:0x02d8, B:89:0x02de, B:92:0x02f2, B:95:0x02fb, B:97:0x0301, B:101:0x0326, B:102:0x0316, B:105:0x0320, B:111:0x0329, B:113:0x0344, B:116:0x0354, B:118:0x0379, B:120:0x03b1, B:122:0x03b6, B:124:0x03be, B:125:0x03c1, B:127:0x03c6, B:128:0x03c9, B:130:0x03d5, B:132:0x03eb, B:135:0x03f1, B:137:0x0400, B:138:0x0412, B:140:0x0434, B:142:0x0445, B:144:0x048d, B:146:0x049f, B:147:0x04b4, B:149:0x04bf, B:150:0x04c8, B:152:0x04ad, B:153:0x050c, B:154:0x047a, B:155:0x0484, B:189:0x028e, B:203:0x0522, B:204:0x0525, B:198:0x02bf, B:251:0x0526, B:258:0x058d, B:260:0x0591, B:262:0x0597, B:264:0x05a2, B:266:0x056f, B:277:0x05ad, B:278:0x05b0), top: B:2:0x0010, inners: #9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void C() {
        /*
            Method dump skipped, instructions count: 1463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d9.C():void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(3:89|90|91)|(5:136|(4:139|(3:141|142|(2:144|(2:146|148)(1:229))(1:231))(1:235)|230|137)|236|149|(1:151)(27:152|(1:154)|155|(2:159|(2:163|(1:165)))|166|(2:168|(1:170))|171|(3:173|(1:175)|176)|177|(1:181)|182|(1:184)|185|(3:188|189|186)|190|191|192|193|194|(2:195|(2:197|(1:199)(1:214))(3:215|216|(1:221)(1:220)))|201|202|203|(1:205)(2:210|211)|206|207|208))|192|193|194|(3:195|(0)(0)|214)|201|202|203|(0)(0)|206|207|208) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:273|(2:275|(7:277|278|(1:280)|44|(0)(0)|47|(0)(0)))|281|282|283|284|285|286|278|(0)|44|(0)(0)|47|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(48:(2:56|(5:58|(1:60)|61|62|63))|64|(2:66|(5:68|(1:70)|71|72|73))|74|75|(1:77)|78|(2:80|(1:84))|85|(3:86|87|88)|(13:(3:89|90|91)|(5:136|(4:139|(3:141|142|(2:144|(2:146|148)(1:229))(1:231))(1:235)|230|137)|236|149|(1:151)(27:152|(1:154)|155|(2:159|(2:163|(1:165)))|166|(2:168|(1:170))|171|(3:173|(1:175)|176)|177|(1:181)|182|(1:184)|185|(3:188|189|186)|190|191|192|193|194|(2:195|(2:197|(1:199)(1:214))(3:215|216|(1:221)(1:220)))|201|202|203|(1:205)(2:210|211)|206|207|208))|192|193|194|(3:195|(0)(0)|214)|201|202|203|(0)(0)|206|207|208)|92|(1:94)|95|(2:97|(1:103)(3:100|101|102))(1:238)|104|(1:106)|107|(1:109)|110|(1:112)|113|(1:117)|118|(1:120)|121|(1:123)|124|(1:128)|129|(1:131)|132|237|(0)|155|(3:157|159|(3:161|163|(0)))|166|(0)|171|(0)|177|(2:179|181)|182|(0)|185|(1:186)|190|191) */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x08fa, code lost:
    
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x09b1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x09b8, code lost:
    
        r2.a.b().r().c("Error storing raw event. appId", com.google.android.gms.measurement.internal.j3.z(r9.a), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x09ce, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x09e9, code lost:
    
        b().r().c("Data loss. Failed to insert raw event metadata. appId", com.google.android.gms.measurement.internal.j3.z(r10.k0()), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x026a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x026b, code lost:
    
        r14.a.b().r().c("Error pruning currencies. appId", com.google.android.gms.measurement.internal.j3.z(r12), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x05cb A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05d8 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x05e5 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0610 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0621 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0660 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x06a4 A[Catch: all -> 0x0148, TRY_LEAVE, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x070c A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x072d A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0752 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x079a A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x07b4 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x081f A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0840 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0860 A[Catch: all -> 0x0148, TRY_LEAVE, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x08f0 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x099b A[Catch: all -> 0x0148, SQLiteException -> 0x09b1, TRY_LEAVE, TryCatch #5 {SQLiteException -> 0x09b1, blocks: (B:203:0x098c, B:205:0x099b), top: B:202:0x098c, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x08fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x057e A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02e9 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x02a5 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0341 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x04c4 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0507 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void D(com.google.android.gms.measurement.internal.zzaw r44, com.google.android.gms.measurement.internal.zzq r45) {
        /*
            Method dump skipped, instructions count: 2622
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d9.D(com.google.android.gms.measurement.internal.zzaw, com.google.android.gms.measurement.internal.zzq):void");
    }

    final boolean E() {
        a().h();
        FileLock fileLock = this.v;
        if (fileLock != null && fileLock.isValid()) {
            b().v().a("Storage concurrent access okay");
            return true;
        }
        this.c.a.z();
        try {
            FileChannel channel = new RandomAccessFile(new File(this.l.f().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.w = channel;
            FileLock tryLock = channel.tryLock();
            this.v = tryLock;
            if (tryLock != null) {
                b().v().a("Storage concurrent access okay");
                return true;
            }
            b().r().a("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e) {
            b().r().b("Failed to acquire storage lock", e);
            return false;
        } catch (IOException e2) {
            b().r().b("Failed to access storage lock file", e2);
            return false;
        } catch (OverlappingFileLockException e3) {
            b().w().b("Storage lock already acquired", e3);
            return false;
        }
    }

    final long F() {
        long a = c().a();
        a8 a8Var = this.i;
        a8Var.i();
        a8Var.h();
        long a2 = a8Var.i.a();
        if (a2 == 0) {
            a2 = a8Var.a.N().u().nextInt(86400000) + 1;
            a8Var.i.b(a2);
        }
        return ((((a + a2) / 1000) / 60) / 60) / 24;
    }

    final j5 S(zzq zzqVar) {
        a().h();
        g();
        x42.l(zzqVar);
        x42.f(zzqVar.m);
        yb4.c();
        v74 v74Var = null;
        if (U().B(zzqVar.m, z2.v0) && !zzqVar.I.isEmpty()) {
            this.B.put(zzqVar.m, new c9(this, zzqVar.I));
        }
        k kVar = this.c;
        R(kVar);
        j5 R = kVar.R(zzqVar.m);
        xs3 c = V(zzqVar.m).c(xs3.b(zzqVar.H));
        ts3 ts3Var = ts3.AD_STORAGE;
        String o = c.i(ts3Var) ? this.i.o(zzqVar.m, zzqVar.A) : "";
        if (R == null) {
            R = new j5(this.l, zzqVar.m);
            if (c.i(ts3.ANALYTICS_STORAGE)) {
                R.h(i0(c));
            }
            if (c.i(ts3Var)) {
                R.F(o);
            }
        } else if (c.i(ts3Var) && o != null && !o.equals(R.a())) {
            R.F(o);
            if (zzqVar.A && !"00000000-0000-0000-0000-000000000000".equals(this.i.n(zzqVar.m, c).first)) {
                R.h(i0(c));
                k kVar2 = this.c;
                R(kVar2);
                if (kVar2.X(zzqVar.m, "_id") != null) {
                    k kVar3 = this.c;
                    R(kVar3);
                    if (kVar3.X(zzqVar.m, "_lair") == null) {
                        i9 i9Var = new i9(zzqVar.m, "auto", "_lair", c().a(), 1L);
                        k kVar4 = this.c;
                        R(kVar4);
                        kVar4.x(i9Var);
                    }
                }
            }
        } else if (TextUtils.isEmpty(R.e0()) && c.i(ts3.ANALYTICS_STORAGE)) {
            R.h(i0(c));
        }
        R.w(zzqVar.n);
        R.f(zzqVar.C);
        if (!TextUtils.isEmpty(zzqVar.w)) {
            R.v(zzqVar.w);
        }
        long j = zzqVar.q;
        if (j != 0) {
            R.x(j);
        }
        if (!TextUtils.isEmpty(zzqVar.o)) {
            R.j(zzqVar.o);
        }
        R.k(zzqVar.v);
        String str = zzqVar.p;
        if (str != null) {
            R.i(str);
        }
        R.s(zzqVar.r);
        R.D(zzqVar.t);
        if (!TextUtils.isEmpty(zzqVar.s)) {
            R.y(zzqVar.s);
        }
        R.g(zzqVar.A);
        R.E(zzqVar.D);
        R.t(zzqVar.E);
        bc4.c();
        if (U().B(null, z2.t0)) {
            R.H(zzqVar.J);
        }
        pa4.c();
        if (U().B(null, z2.l0)) {
            R.G(zzqVar.F);
        } else {
            pa4.c();
            if (U().B(null, z2.k0)) {
                R.G(null);
            }
        }
        if (R.K()) {
            k kVar5 = this.c;
            R(kVar5);
            kVar5.p(R);
        }
        return R;
    }

    public final b T() {
        b bVar = this.f;
        R(bVar);
        return bVar;
    }

    public final g U() {
        return ((n4) x42.l(this.l)).z();
    }

    final xs3 V(String str) {
        String str2;
        xs3 xs3Var = xs3.b;
        a().h();
        g();
        xs3 xs3Var2 = (xs3) this.A.get(str);
        if (xs3Var2 != null) {
            return xs3Var2;
        }
        k kVar = this.c;
        R(kVar);
        x42.l(str);
        kVar.h();
        kVar.i();
        Cursor cursor = null;
        try {
            try {
                cursor = kVar.P().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                if (cursor.moveToFirst()) {
                    str2 = cursor.getString(0);
                    cursor.close();
                } else {
                    cursor.close();
                    str2 = "G1";
                }
                xs3 b = xs3.b(str2);
                A(str, b);
                return b;
            } catch (SQLiteException e) {
                kVar.a.b().r().c("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final k W() {
        k kVar = this.c;
        R(kVar);
        return kVar;
    }

    public final e3 X() {
        return this.l.D();
    }

    public final o3 Y() {
        o3 o3Var = this.b;
        R(o3Var);
        return o3Var;
    }

    public final q3 Z() {
        q3 q3Var = this.d;
        if (q3Var != null) {
            return q3Var;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final l4 a() {
        return ((n4) x42.l(this.l)).a();
    }

    public final h4 a0() {
        h4 h4Var = this.a;
        R(h4Var);
        return h4Var;
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final j3 b() {
        return ((n4) x42.l(this.l)).b();
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final j10 c() {
        return ((n4) x42.l(this.l)).c();
    }

    final n4 c0() {
        return this.l;
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final c d() {
        throw null;
    }

    public final q6 d0() {
        q6 q6Var = this.h;
        R(q6Var);
        return q6Var;
    }

    final void e() {
        a().h();
        g();
        if (this.n) {
            return;
        }
        this.n = true;
        if (E()) {
            FileChannel fileChannel = this.w;
            a().h();
            int i = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                b().r().a("Bad channel to read from");
            } else {
                ByteBuffer allocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int read = fileChannel.read(allocate);
                    if (read == 4) {
                        allocate.flip();
                        i = allocate.getInt();
                    } else if (read != -1) {
                        b().w().b("Unexpected data length. Bytes read", Integer.valueOf(read));
                    }
                } catch (IOException e) {
                    b().r().b("Failed to read from channel", e);
                }
            }
            int p = this.l.B().p();
            a().h();
            if (i > p) {
                b().r().c("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i), Integer.valueOf(p));
                return;
            }
            if (i < p) {
                FileChannel fileChannel2 = this.w;
                a().h();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    b().r().a("Bad channel to read from");
                } else {
                    ByteBuffer allocate2 = ByteBuffer.allocate(4);
                    allocate2.putInt(p);
                    allocate2.flip();
                    try {
                        fileChannel2.truncate(0L);
                        fileChannel2.write(allocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            b().r().b("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        b().v().c("Storage version upgraded. Previous, current version", Integer.valueOf(i), Integer.valueOf(p));
                        return;
                    } catch (IOException e2) {
                        b().r().b("Failed to write to channel", e2);
                    }
                }
                b().r().c("Storage version upgrade failed. Previous, current version", Integer.valueOf(i), Integer.valueOf(p));
            }
        }
    }

    public final a8 e0() {
        return this.i;
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final Context f() {
        return this.l.f();
    }

    final void g() {
        if (!this.m) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    public final g9 g0() {
        g9 g9Var = this.g;
        R(g9Var);
        return g9Var;
    }

    final void h(String str, b24 b24Var) {
        int w;
        int indexOf;
        yb4.c();
        if (U().B(str, z2.o0)) {
            h4 h4Var = this.a;
            R(h4Var);
            Set y = h4Var.y(str);
            if (y != null) {
                b24Var.w0(y);
            }
        }
        if (U().B(str, z2.q0)) {
            h4 h4Var2 = this.a;
            R(h4Var2);
            if (h4Var2.J(str)) {
                b24Var.D0();
            }
            h4 h4Var3 = this.a;
            R(h4Var3);
            if (h4Var3.M(str)) {
                if (U().B(str, z2.A0)) {
                    String m0 = b24Var.m0();
                    if (!TextUtils.isEmpty(m0) && (indexOf = m0.indexOf(".")) != -1) {
                        b24Var.S(m0.substring(0, indexOf));
                    }
                } else {
                    b24Var.I0();
                }
            }
        }
        if (U().B(str, z2.r0)) {
            h4 h4Var4 = this.a;
            R(h4Var4);
            if (h4Var4.N(str) && (w = g9.w(b24Var, "_id")) != -1) {
                b24Var.v(w);
            }
        }
        if (U().B(str, z2.s0)) {
            h4 h4Var5 = this.a;
            R(h4Var5);
            if (h4Var5.L(str)) {
                b24Var.E0();
            }
        }
        if (U().B(str, z2.v0)) {
            h4 h4Var6 = this.a;
            R(h4Var6);
            if (h4Var6.I(str)) {
                b24Var.B0();
                if (U().B(str, z2.w0)) {
                    c9 c9Var = (c9) this.B.get(str);
                    if (c9Var == null || c9Var.b + U().r(str, z2.T) < c().b()) {
                        c9Var = new c9(this);
                        this.B.put(str, c9Var);
                    }
                    b24Var.L(c9Var.a);
                }
            }
        }
        if (U().B(str, z2.x0)) {
            h4 h4Var7 = this.a;
            R(h4Var7);
            if (h4Var7.K(str)) {
                b24Var.M0();
            }
        }
    }

    public final k9 h0() {
        return ((n4) x42.l(this.l)).N();
    }

    final void i(j5 j5Var) {
        defpackage.z7 z7Var;
        defpackage.z7 z7Var2;
        a().h();
        if (TextUtils.isEmpty(j5Var.i0()) && TextUtils.isEmpty(j5Var.b0())) {
            n((String) x42.l(j5Var.d0()), 204, null, null, null);
            return;
        }
        u8 u8Var = this.j;
        Uri.Builder builder = new Uri.Builder();
        String i0 = j5Var.i0();
        if (TextUtils.isEmpty(i0)) {
            i0 = j5Var.b0();
        }
        defpackage.z7 z7Var3 = null;
        Uri.Builder appendQueryParameter = builder.scheme((String) z2.f.a(null)).encodedAuthority((String) z2.g.a(null)).path("config/app/".concat(String.valueOf(i0))).appendQueryParameter("platform", "android");
        u8Var.a.z().q();
        appendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(73000L)).appendQueryParameter("runtime_version", "0");
        yb4.c();
        if (!u8Var.a.z().B(j5Var.d0(), z2.m0)) {
            builder.appendQueryParameter("app_instance_id", j5Var.e0());
        }
        String uri = builder.build().toString();
        try {
            String str = (String) x42.l(j5Var.d0());
            URL url = new URL(uri);
            b().v().b("Fetching remote configuration", str);
            h4 h4Var = this.a;
            R(h4Var);
            t04 t = h4Var.t(str);
            h4 h4Var2 = this.a;
            R(h4Var2);
            String v = h4Var2.v(str);
            if (t != null) {
                if (TextUtils.isEmpty(v)) {
                    z7Var2 = null;
                } else {
                    z7Var2 = new defpackage.z7();
                    z7Var2.put("If-Modified-Since", v);
                }
                yb4.c();
                if (U().B(null, z2.y0)) {
                    h4 h4Var3 = this.a;
                    R(h4Var3);
                    String u = h4Var3.u(str);
                    if (!TextUtils.isEmpty(u)) {
                        if (z7Var2 == null) {
                            z7Var2 = new defpackage.z7();
                        }
                        z7Var3 = z7Var2;
                        z7Var3.put("If-None-Match", u);
                    }
                }
                z7Var = z7Var2;
                this.s = true;
                o3 o3Var = this.b;
                R(o3Var);
                x8 x8Var = new x8(this);
                o3Var.h();
                o3Var.i();
                x42.l(url);
                x42.l(x8Var);
                o3Var.a.a().y(new n3(o3Var, str, url, null, z7Var, x8Var));
            }
            z7Var = z7Var3;
            this.s = true;
            o3 o3Var2 = this.b;
            R(o3Var2);
            x8 x8Var2 = new x8(this);
            o3Var2.h();
            o3Var2.i();
            x42.l(url);
            x42.l(x8Var2);
            o3Var2.a.a().y(new n3(o3Var2, str, url, null, z7Var, x8Var2));
        } catch (MalformedURLException unused) {
            b().r().c("Failed to parse config URL. Not fetching. appId", j3.z(j5Var.d0()), uri);
        }
    }

    final String i0(xs3 xs3Var) {
        if (!xs3Var.i(ts3.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        h0().u().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final void j(zzaw zzawVar, zzq zzqVar) {
        zzaw zzawVar2;
        List<zzac> b0;
        List<zzac> b02;
        List<zzac> b03;
        String str;
        x42.l(zzqVar);
        x42.f(zzqVar.m);
        a().h();
        g();
        String str2 = zzqVar.m;
        long j = zzawVar.p;
        k3 b = k3.b(zzawVar);
        a().h();
        r6 r6Var = null;
        if (this.C != null && (str = this.D) != null && str.equals(str2)) {
            r6Var = this.C;
        }
        int i = 0;
        k9.y(r6Var, b.d, false);
        zzaw a = b.a();
        R(this.g);
        if (g9.m(a, zzqVar)) {
            if (!zzqVar.t) {
                S(zzqVar);
                return;
            }
            List list = zzqVar.F;
            if (list == null) {
                zzawVar2 = a;
            } else if (!list.contains(a.m)) {
                b().q().d("Dropping non-safelisted event. appId, event name, origin", str2, a.m, a.o);
                return;
            } else {
                Bundle o0 = a.n.o0();
                o0.putLong("ga_safelisted", 1L);
                zzawVar2 = new zzaw(a.m, new zzau(o0), a.o, a.p);
            }
            k kVar = this.c;
            R(kVar);
            kVar.e0();
            try {
                k kVar2 = this.c;
                R(kVar2);
                x42.f(str2);
                kVar2.h();
                kVar2.i();
                if (j < 0) {
                    kVar2.a.b().w().c("Invalid time querying timed out conditional properties", j3.z(str2), Long.valueOf(j));
                    b0 = Collections.EMPTY_LIST;
                } else {
                    b0 = kVar2.b0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j)});
                }
                for (zzac zzacVar : b0) {
                    if (zzacVar != null) {
                        b().v().d("User property timed out", zzacVar.m, this.l.D().f(zzacVar.o.n), zzacVar.o.m0());
                        zzaw zzawVar3 = zzacVar.s;
                        if (zzawVar3 != null) {
                            D(new zzaw(zzawVar3, j), zzqVar);
                        }
                        k kVar3 = this.c;
                        R(kVar3);
                        kVar3.J(str2, zzacVar.o.n);
                    }
                }
                k kVar4 = this.c;
                R(kVar4);
                x42.f(str2);
                kVar4.h();
                kVar4.i();
                if (j < 0) {
                    kVar4.a.b().w().c("Invalid time querying expired conditional properties", j3.z(str2), Long.valueOf(j));
                    b02 = Collections.EMPTY_LIST;
                } else {
                    b02 = kVar4.b0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(b02.size());
                for (zzac zzacVar2 : b02) {
                    if (zzacVar2 != null) {
                        b().v().d("User property expired", zzacVar2.m, this.l.D().f(zzacVar2.o.n), zzacVar2.o.m0());
                        k kVar5 = this.c;
                        R(kVar5);
                        kVar5.m(str2, zzacVar2.o.n);
                        zzaw zzawVar4 = zzacVar2.w;
                        if (zzawVar4 != null) {
                            arrayList.add(zzawVar4);
                        }
                        k kVar6 = this.c;
                        R(kVar6);
                        kVar6.J(str2, zzacVar2.o.n);
                    }
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    D(new zzaw((zzaw) obj, j), zzqVar);
                }
                k kVar7 = this.c;
                R(kVar7);
                String str3 = zzawVar2.m;
                x42.f(str2);
                x42.f(str3);
                kVar7.h();
                kVar7.i();
                if (j < 0) {
                    kVar7.a.b().w().d("Invalid time querying triggered conditional properties", j3.z(str2), kVar7.a.D().d(str3), Long.valueOf(j));
                    b03 = Collections.EMPTY_LIST;
                } else {
                    b03 = kVar7.b0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j)});
                }
                ArrayList arrayList2 = new ArrayList(b03.size());
                for (zzac zzacVar3 : b03) {
                    if (zzacVar3 != null) {
                        zzlc zzlcVar = zzacVar3.o;
                        i9 i9Var = new i9((String) x42.l(zzacVar3.m), zzacVar3.n, zzlcVar.n, j, x42.l(zzlcVar.m0()));
                        k kVar8 = this.c;
                        R(kVar8);
                        if (kVar8.x(i9Var)) {
                            b().v().d("User property triggered", zzacVar3.m, this.l.D().f(i9Var.c), i9Var.e);
                        } else {
                            b().r().d("Too many active user properties, ignoring", j3.z(zzacVar3.m), this.l.D().f(i9Var.c), i9Var.e);
                        }
                        zzaw zzawVar5 = zzacVar3.u;
                        if (zzawVar5 != null) {
                            arrayList2.add(zzawVar5);
                        }
                        zzacVar3.o = new zzlc(i9Var);
                        zzacVar3.q = true;
                        k kVar9 = this.c;
                        R(kVar9);
                        kVar9.w(zzacVar3);
                    }
                }
                D(zzawVar2, zzqVar);
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    D(new zzaw((zzaw) obj2, j), zzqVar);
                }
                k kVar10 = this.c;
                R(kVar10);
                kVar10.o();
                k kVar11 = this.c;
                R(kVar11);
                kVar11.f0();
            } catch (Throwable th) {
                k kVar12 = this.c;
                R(kVar12);
                kVar12.f0();
                throw th;
            }
        }
    }

    final String j0(zzq zzqVar) {
        try {
            return (String) a().s(new y8(this, zzqVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            b().r().c("Failed to get app instance id. appId", j3.z(zzqVar.m), e);
            return null;
        }
    }

    final void k(zzaw zzawVar, String str) {
        k kVar = this.c;
        R(kVar);
        j5 R = kVar.R(str);
        if (R == null || TextUtils.isEmpty(R.g0())) {
            b().q().b("No app data available; dropping event", str);
            return;
        }
        Boolean J = J(R);
        if (J == null) {
            if (!"_ui".equals(zzawVar.m)) {
                b().w().b("Could not find package. appId", j3.z(str));
            }
        } else if (!J.booleanValue()) {
            b().r().b("App version does not match; dropping event. appId", j3.z(str));
            return;
        }
        String i0 = R.i0();
        String g0 = R.g0();
        long L = R.L();
        String f0 = R.f0();
        long W = R.W();
        long T = R.T();
        boolean J2 = R.J();
        String h0 = R.h0();
        R.A();
        l(zzawVar, new zzq(str, i0, g0, L, f0, W, T, (String) null, J2, false, h0, 0L, 0L, 0, R.I(), false, R.b0(), R.a0(), R.U(), R.c(), (String) null, V(str).h(), "", (String) null));
    }

    final void l(zzaw zzawVar, zzq zzqVar) {
        x42.f(zzqVar.m);
        k3 b = k3.b(zzawVar);
        k9 h0 = h0();
        Bundle bundle = b.d;
        k kVar = this.c;
        R(kVar);
        h0.z(bundle, kVar.Q(zzqVar.m));
        h0().A(b, U().n(zzqVar.m));
        zzaw a = b.a();
        if ("_cmp".equals(a.m) && "referrer API v2".equals(a.n.s0("_cis"))) {
            String s0 = a.n.s0("gclid");
            if (!TextUtils.isEmpty(s0)) {
                B(new zzlc("_lgclid", a.p, s0, "auto"), zzqVar);
            }
        }
        j(a, zzqVar);
    }

    final void l0(Runnable runnable) {
        a().h();
        if (this.p == null) {
            this.p = new ArrayList();
        }
        this.p.add(runnable);
    }

    final void m() {
        this.r++;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:5:0x0030, B:13:0x004e, B:14:0x0190, B:25:0x006b, B:29:0x00bd, B:30:0x00ae, B:33:0x00c5, B:35:0x00d1, B:37:0x00d7, B:38:0x00df, B:41:0x00f0, B:43:0x00fc, B:45:0x0102, B:49:0x010f, B:52:0x0144, B:54:0x0159, B:55:0x0178, B:57:0x0183, B:59:0x0189, B:60:0x018d, B:61:0x0167, B:62:0x0128, B:64:0x0133), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011a A[Catch: all -> 0x0013, TRY_ENTER, TryCatch #1 {all -> 0x0013, blocks: (B:82:0x0010, B:3:0x0016, B:15:0x0198, B:16:0x011f, B:51:0x011a, B:66:0x013e, B:75:0x019e, B:76:0x01a6, B:5:0x0030, B:13:0x004e, B:14:0x0190, B:25:0x006b, B:29:0x00bd, B:30:0x00ae, B:33:0x00c5, B:35:0x00d1, B:37:0x00d7, B:38:0x00df, B:41:0x00f0, B:43:0x00fc, B:45:0x0102, B:49:0x010f, B:52:0x0144, B:54:0x0159, B:55:0x0178, B:57:0x0183, B:59:0x0189, B:60:0x018d, B:61:0x0167, B:62:0x0128, B:64:0x0133), top: B:81:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0159 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:5:0x0030, B:13:0x004e, B:14:0x0190, B:25:0x006b, B:29:0x00bd, B:30:0x00ae, B:33:0x00c5, B:35:0x00d1, B:37:0x00d7, B:38:0x00df, B:41:0x00f0, B:43:0x00fc, B:45:0x0102, B:49:0x010f, B:52:0x0144, B:54:0x0159, B:55:0x0178, B:57:0x0183, B:59:0x0189, B:60:0x018d, B:61:0x0167, B:62:0x0128, B:64:0x0133), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0183 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:5:0x0030, B:13:0x004e, B:14:0x0190, B:25:0x006b, B:29:0x00bd, B:30:0x00ae, B:33:0x00c5, B:35:0x00d1, B:37:0x00d7, B:38:0x00df, B:41:0x00f0, B:43:0x00fc, B:45:0x0102, B:49:0x010f, B:52:0x0144, B:54:0x0159, B:55:0x0178, B:57:0x0183, B:59:0x0189, B:60:0x018d, B:61:0x0167, B:62:0x0128, B:64:0x0133), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0167 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:5:0x0030, B:13:0x004e, B:14:0x0190, B:25:0x006b, B:29:0x00bd, B:30:0x00ae, B:33:0x00c5, B:35:0x00d1, B:37:0x00d7, B:38:0x00df, B:41:0x00f0, B:43:0x00fc, B:45:0x0102, B:49:0x010f, B:52:0x0144, B:54:0x0159, B:55:0x0178, B:57:0x0183, B:59:0x0189, B:60:0x018d, B:61:0x0167, B:62:0x0128, B:64:0x0133), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0133 A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:5:0x0030, B:13:0x004e, B:14:0x0190, B:25:0x006b, B:29:0x00bd, B:30:0x00ae, B:33:0x00c5, B:35:0x00d1, B:37:0x00d7, B:38:0x00df, B:41:0x00f0, B:43:0x00fc, B:45:0x0102, B:49:0x010f, B:52:0x0144, B:54:0x0159, B:55:0x0178, B:57:0x0183, B:59:0x0189, B:60:0x018d, B:61:0x0167, B:62:0x0128, B:64:0x0133), top: B:4:0x0030, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void n(java.lang.String r9, int r10, java.lang.Throwable r11, byte[] r12, java.util.Map r13) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d9.n(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    final void o(boolean z) {
        M();
    }

    final void p(int i, Throwable th, byte[] bArr, String str) {
        k kVar;
        long longValue;
        a().h();
        g();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.t = false;
                K();
                throw th2;
            }
        }
        List<Long> list = (List) x42.l(this.x);
        this.x = null;
        if (i != 200) {
            if (i == 204) {
                i = 204;
            }
            b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
            this.i.h.b(c().a());
            if (i != 503 || i == 429) {
                this.i.f.b(c().a());
            }
            k kVar2 = this.c;
            R(kVar2);
            kVar2.g0(list);
            M();
            this.t = false;
            K();
        }
        if (th == null) {
            try {
                this.i.g.b(c().a());
                this.i.h.b(0L);
                M();
                b().v().c("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                k kVar3 = this.c;
                R(kVar3);
                kVar3.e0();
                try {
                    for (Long l : list) {
                        try {
                            kVar = this.c;
                            R(kVar);
                            longValue = l.longValue();
                            kVar.h();
                            kVar.i();
                            try {
                            } catch (SQLiteException e) {
                                kVar.a.b().r().b("Failed to delete a bundle in a queue table", e);
                                throw e;
                            }
                        } catch (SQLiteException e2) {
                            List list2 = this.y;
                            if (list2 == null || !list2.contains(l)) {
                                throw e2;
                            }
                        }
                        if (kVar.P().delete("queue", "rowid=?", new String[]{String.valueOf(longValue)}) != 1) {
                            throw new SQLiteException("Deleted fewer rows from queue than expected");
                        }
                    }
                    k kVar4 = this.c;
                    R(kVar4);
                    kVar4.o();
                    k kVar5 = this.c;
                    R(kVar5);
                    kVar5.f0();
                    this.y = null;
                    o3 o3Var = this.b;
                    R(o3Var);
                    if (o3Var.m() && O()) {
                        C();
                    } else {
                        this.z = -1L;
                        M();
                    }
                    this.o = 0L;
                } catch (Throwable th3) {
                    k kVar6 = this.c;
                    R(kVar6);
                    kVar6.f0();
                    throw th3;
                }
            } catch (SQLiteException e3) {
                b().r().b("Database error while trying to delete uploaded bundles", e3);
                this.o = c().b();
                b().v().b("Disable upload, time", Long.valueOf(this.o));
            }
            this.t = false;
            K();
        }
        b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
        this.i.h.b(c().a());
        if (i != 503) {
        }
        this.i.f.b(c().a());
        k kVar22 = this.c;
        R(kVar22);
        kVar22.g0(list);
        M();
        this.t = false;
        K();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(2:94|95)|(2:97|(9:99|(3:101|(2:103|(1:105))(1:126)|125)(1:127)|106|(1:108)(1:124)|109|110|111|112|(4:114|(1:116)(1:120)|117|(1:119))))|128|111|112|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x04be, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x04bf, code lost:
    
        b().r().c("Application info is null, first open report might be inaccurate. appId", com.google.android.gms.measurement.internal.j3.z(r8), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x04d2 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:123:0x04bf, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x054d A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:123:0x04bf, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0270 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:123:0x04bf, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011e A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:123:0x04bf, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0203 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:123:0x04bf, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x023d A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:123:0x04bf, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0261 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:123:0x04bf, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0280 A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:123:0x04bf, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void q(com.google.android.gms.measurement.internal.zzq r26) {
        /*
            Method dump skipped, instructions count: 1412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d9.q(com.google.android.gms.measurement.internal.zzq):void");
    }

    final void r() {
        this.q++;
    }

    final void s(zzac zzacVar) {
        zzq I = I((String) x42.l(zzacVar.m));
        if (I != null) {
            t(zzacVar, I);
        }
    }

    final void t(zzac zzacVar, zzq zzqVar) {
        x42.l(zzacVar);
        x42.f(zzacVar.m);
        x42.l(zzacVar.o);
        x42.f(zzacVar.o.n);
        a().h();
        g();
        if (Q(zzqVar)) {
            if (!zzqVar.t) {
                S(zzqVar);
                return;
            }
            k kVar = this.c;
            R(kVar);
            kVar.e0();
            try {
                S(zzqVar);
                String str = (String) x42.l(zzacVar.m);
                k kVar2 = this.c;
                R(kVar2);
                zzac S = kVar2.S(str, zzacVar.o.n);
                if (S != null) {
                    b().q().c("Removing conditional user property", zzacVar.m, this.l.D().f(zzacVar.o.n));
                    k kVar3 = this.c;
                    R(kVar3);
                    kVar3.J(str, zzacVar.o.n);
                    if (S.q) {
                        k kVar4 = this.c;
                        R(kVar4);
                        kVar4.m(str, zzacVar.o.n);
                    }
                    zzaw zzawVar = zzacVar.w;
                    if (zzawVar != null) {
                        zzau zzauVar = zzawVar.n;
                        D((zzaw) x42.l(h0().w0(str, ((zzaw) x42.l(zzacVar.w)).m, zzauVar != null ? zzauVar.o0() : null, S.n, zzacVar.w.p, true, true)), zzqVar);
                    }
                } else {
                    b().w().c("Conditional user property doesn't exist", j3.z(zzacVar.m), this.l.D().f(zzacVar.o.n));
                }
                k kVar5 = this.c;
                R(kVar5);
                kVar5.o();
                k kVar6 = this.c;
                R(kVar6);
                kVar6.f0();
            } catch (Throwable th) {
                k kVar7 = this.c;
                R(kVar7);
                kVar7.f0();
                throw th;
            }
        }
    }

    final void u(zzlc zzlcVar, zzq zzqVar) {
        a().h();
        g();
        if (Q(zzqVar)) {
            if (!zzqVar.t) {
                S(zzqVar);
                return;
            }
            if ("_npa".equals(zzlcVar.n) && zzqVar.D != null) {
                b().q().a("Falling back to manifest metadata value for ad personalization");
                B(new zzlc("_npa", c().a(), Long.valueOf(true != zzqVar.D.booleanValue() ? 0L : 1L), "auto"), zzqVar);
                return;
            }
            b().q().b("Removing user property", this.l.D().f(zzlcVar.n));
            k kVar = this.c;
            R(kVar);
            kVar.e0();
            try {
                S(zzqVar);
                if ("_id".equals(zzlcVar.n)) {
                    k kVar2 = this.c;
                    R(kVar2);
                    kVar2.m((String) x42.l(zzqVar.m), "_lair");
                }
                k kVar3 = this.c;
                R(kVar3);
                kVar3.m((String) x42.l(zzqVar.m), zzlcVar.n);
                k kVar4 = this.c;
                R(kVar4);
                kVar4.o();
                b().q().b("User property removed", this.l.D().f(zzlcVar.n));
                k kVar5 = this.c;
                R(kVar5);
                kVar5.f0();
            } catch (Throwable th) {
                k kVar6 = this.c;
                R(kVar6);
                kVar6.f0();
                throw th;
            }
        }
    }

    final void v(zzq zzqVar) {
        if (this.x != null) {
            ArrayList arrayList = new ArrayList();
            this.y = arrayList;
            arrayList.addAll(this.x);
        }
        k kVar = this.c;
        R(kVar);
        String str = (String) x42.l(zzqVar.m);
        x42.f(str);
        kVar.h();
        kVar.i();
        try {
            SQLiteDatabase P = kVar.P();
            String[] strArr = {str};
            int delete = P.delete("apps", "app_id=?", strArr) + P.delete("events", "app_id=?", strArr) + P.delete("user_attributes", "app_id=?", strArr) + P.delete("conditional_properties", "app_id=?", strArr) + P.delete("raw_events", "app_id=?", strArr) + P.delete("raw_events_metadata", "app_id=?", strArr) + P.delete("queue", "app_id=?", strArr) + P.delete("audience_filter_values", "app_id=?", strArr) + P.delete("main_event_params", "app_id=?", strArr) + P.delete("default_event_params", "app_id=?", strArr);
            if (delete > 0) {
                kVar.a.b().v().c("Reset analytics data. app, records", str, Integer.valueOf(delete));
            }
        } catch (SQLiteException e) {
            kVar.a.b().r().c("Error resetting analytics data. appId, error", j3.z(str), e);
        }
        if (zzqVar.t) {
            q(zzqVar);
        }
    }

    public final void w(String str, r6 r6Var) {
        a().h();
        String str2 = this.D;
        if (str2 == null || str2.equals(str) || r6Var != null) {
            this.D = str;
            this.C = r6Var;
        }
    }

    protected final void x() {
        a().h();
        k kVar = this.c;
        R(kVar);
        kVar.h0();
        if (this.i.g.a() == 0) {
            this.i.g.b(c().a());
        }
        M();
    }

    final void y(zzac zzacVar) {
        zzq I = I((String) x42.l(zzacVar.m));
        if (I != null) {
            z(zzacVar, I);
        }
    }

    final void z(zzac zzacVar, zzq zzqVar) {
        x42.l(zzacVar);
        x42.f(zzacVar.m);
        x42.l(zzacVar.n);
        x42.l(zzacVar.o);
        x42.f(zzacVar.o.n);
        a().h();
        g();
        if (Q(zzqVar)) {
            if (!zzqVar.t) {
                S(zzqVar);
                return;
            }
            zzac zzacVar2 = new zzac(zzacVar);
            boolean z = false;
            zzacVar2.q = false;
            k kVar = this.c;
            R(kVar);
            kVar.e0();
            try {
                k kVar2 = this.c;
                R(kVar2);
                zzac S = kVar2.S((String) x42.l(zzacVar2.m), zzacVar2.o.n);
                if (S != null && !S.n.equals(zzacVar2.n)) {
                    b().w().d("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.l.D().f(zzacVar2.o.n), zzacVar2.n, S.n);
                }
                if (S != null && S.q) {
                    zzacVar2.n = S.n;
                    zzacVar2.p = S.p;
                    zzacVar2.t = S.t;
                    zzacVar2.r = S.r;
                    zzacVar2.u = S.u;
                    zzacVar2.q = true;
                    zzlc zzlcVar = zzacVar2.o;
                    zzacVar2.o = new zzlc(zzlcVar.n, S.o.o, zzlcVar.m0(), S.o.r);
                } else if (TextUtils.isEmpty(zzacVar2.r)) {
                    zzlc zzlcVar2 = zzacVar2.o;
                    zzacVar2.o = new zzlc(zzlcVar2.n, zzacVar2.p, zzlcVar2.m0(), zzacVar2.o.r);
                    zzacVar2.q = true;
                    z = true;
                }
                if (zzacVar2.q) {
                    zzlc zzlcVar3 = zzacVar2.o;
                    i9 i9Var = new i9((String) x42.l(zzacVar2.m), zzacVar2.n, zzlcVar3.n, zzlcVar3.o, x42.l(zzlcVar3.m0()));
                    k kVar3 = this.c;
                    R(kVar3);
                    if (kVar3.x(i9Var)) {
                        b().q().d("User property updated immediately", zzacVar2.m, this.l.D().f(i9Var.c), i9Var.e);
                    } else {
                        b().r().d("(2)Too many active user properties, ignoring", j3.z(zzacVar2.m), this.l.D().f(i9Var.c), i9Var.e);
                    }
                    if (z && zzacVar2.u != null) {
                        D(new zzaw(zzacVar2.u, zzacVar2.p), zzqVar);
                    }
                }
                k kVar4 = this.c;
                R(kVar4);
                if (kVar4.w(zzacVar2)) {
                    b().q().d("Conditional property added", zzacVar2.m, this.l.D().f(zzacVar2.o.n), zzacVar2.o.m0());
                } else {
                    b().r().d("Too many conditional properties, ignoring", j3.z(zzacVar2.m), this.l.D().f(zzacVar2.o.n), zzacVar2.o.m0());
                }
                k kVar5 = this.c;
                R(kVar5);
                kVar5.o();
                k kVar6 = this.c;
                R(kVar6);
                kVar6.f0();
            } catch (Throwable th) {
                k kVar7 = this.c;
                R(kVar7);
                kVar7.f0();
                throw th;
            }
        }
    }
}
