package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import defpackage.bu2;
import defpackage.gf;
import defpackage.lb;
import defpackage.n30;
import defpackage.oy1;
import defpackage.s61;
import defpackage.sz1;
import defpackage.t30;
import defpackage.u51;
import defpackage.z30;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@SuppressLint({"ThreadPoolCreation"})
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    static final u51 a = new u51(new oy1() { // from class: mk0
        @Override // defpackage.oy1
        public final Object get() {
            ScheduledExecutorService m;
            m = ExecutorsRegistrar.m(Executors.newFixedThreadPool(4, ExecutorsRegistrar.k("Firebase Background", 10, ExecutorsRegistrar.i())));
            return m;
        }
    });
    static final u51 b = new u51(new oy1() { // from class: nk0
        @Override // defpackage.oy1
        public final Object get() {
            ScheduledExecutorService m;
            m = ExecutorsRegistrar.m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.k("Firebase Lite", 0, ExecutorsRegistrar.l())));
            return m;
        }
    });
    static final u51 c = new u51(new oy1() { // from class: ok0
        @Override // defpackage.oy1
        public final Object get() {
            ScheduledExecutorService m;
            m = ExecutorsRegistrar.m(Executors.newCachedThreadPool(ExecutorsRegistrar.j("Firebase Blocking", 11)));
            return m;
        }
    });
    static final u51 d = new u51(new oy1() { // from class: pk0
        @Override // defpackage.oy1
        public final Object get() {
            ScheduledExecutorService newSingleThreadScheduledExecutor;
            newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.j("Firebase Scheduler", 0));
            return newSingleThreadScheduledExecutor;
        }
    });

    public static /* synthetic */ ScheduledExecutorService a(t30 t30Var) {
        return (ScheduledExecutorService) b.get();
    }

    public static /* synthetic */ ScheduledExecutorService e(t30 t30Var) {
        return (ScheduledExecutorService) c.get();
    }

    public static /* synthetic */ ScheduledExecutorService g(t30 t30Var) {
        return (ScheduledExecutorService) a.get();
    }

    private static StrictMode.ThreadPolicy i() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            detectNetwork.detectResourceMismatches();
            if (i >= 26) {
                detectNetwork.detectUnbufferedIo();
            }
        }
        return detectNetwork.penaltyLog().build();
    }

    private static ThreadFactory j(String str, int i) {
        return new b(str, i, null);
    }

    private static ThreadFactory k(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return new b(str, i, threadPolicy);
    }

    private static StrictMode.ThreadPolicy l() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ScheduledExecutorService m(ExecutorService executorService) {
        return new o(executorService, (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(n30.d(sz1.a(lb.class, ScheduledExecutorService.class), sz1.a(lb.class, ExecutorService.class), sz1.a(lb.class, Executor.class)).f(new z30() { // from class: qk0
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                return ExecutorsRegistrar.g(t30Var);
            }
        }).d(), n30.d(sz1.a(gf.class, ScheduledExecutorService.class), sz1.a(gf.class, ExecutorService.class), sz1.a(gf.class, Executor.class)).f(new z30() { // from class: rk0
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                return ExecutorsRegistrar.e(t30Var);
            }
        }).d(), n30.d(sz1.a(s61.class, ScheduledExecutorService.class), sz1.a(s61.class, ExecutorService.class), sz1.a(s61.class, Executor.class)).f(new z30() { // from class: sk0
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                return ExecutorsRegistrar.a(t30Var);
            }
        }).d(), n30.c(sz1.a(bu2.class, Executor.class)).f(new z30() { // from class: tk0
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                Executor executor;
                executor = zt2.INSTANCE;
                return executor;
            }
        }).d());
    }
}
