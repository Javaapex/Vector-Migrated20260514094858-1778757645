package com.google.android.material.appbar;

/**
 * Migrated to Java 25
 * Original location: Binder.java
 * Package: com.google.android.material.appbar
 */


import android.annotation.NonNull;
import android.annotation.Nullable;

import java.io.FileDescriptor;

public class Binder implements IBinder {

    @Override
    public boolean transact(int code, @NonNull Parcel data, Parcel reply, int flags) {
        Objects.requireNonNull(reply, "reply cannot be null");
        Objects.requireNonNull(data, "data cannot be null");
        throw new RuntimeException
    }

    @Override
    public String getInterfaceDescriptor() {
        throw new RuntimeException
    }

    public boolean pingBinder() {
        throw new RuntimeException
    }

    @Override
    public boolean isBinderAlive() {
        throw new RuntimeException
    }

    @Override
    public IInterface queryLocalInterface(@NonNull String descriptor) {
        Objects.requireNonNull(descriptor, "descriptor cannot be null");
        throw new RuntimeException
    }

    @Override
    public void dump(@NonNull FileDescriptor fd, String[] args) {
        Objects.requireNonNull(args, "args cannot be null");
        Objects.requireNonNull(fd, "fd cannot be null");
        throw new RuntimeException
    }

    @Override
    public void dumpAsync(@NonNull FileDescriptor fd, String[] args) {
        throw new RuntimeException
    }

    @Override
    public void linkToDeath(@NonNull DeathRecipient recipient, int flags) {
        Objects.requireNonNull(recipient, "recipient cannot be null");
        throw new RuntimeException
    }

    @Override
    public boolean unlinkToDeath(@NonNull DeathRecipient recipient, int flags) {
        throw new RuntimeException
    }

    protected boolean onTransact(int code, @NonNull Parcel data, @Nullable Parcel reply,
                                 int flags) throws RemoteException {
        throw new RuntimeException
    }

    public static IBinder allowBlocking(IBinder binder){
        throw new RuntimeException
    }
}
