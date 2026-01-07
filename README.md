---

## Yocto Project–Based Build Environment (Raspberry Pi 5)

This project is a **Yocto Project–based build environment** specifically configured for **Raspberry Pi 5**.  
The Yocto Project is an open-source collaboration project that enables developers to create **custom Linux distributions** for embedded systems, independent of the underlying hardware architecture.

This workspace allows building **tailored Linux images**, custom applications, and board-specific configurations for embedded devices.

---

## Build System Overview

- Uses the **Yocto Project** with **Poky** (Yocto reference distribution) as the build system
- Leverages **BitBake** for image and package generation
- Designed for **custom embedded Linux image development** on Raspberry Pi 5

---

## Layer Architecture

The project follows standard Yocto layer separation for maintainability and scalability.

### Core Layers
- **poky-rpi/**
  - Contains the core Yocto Project infrastructure
  - Includes BitBake, OpenEmbedded core metadata, and reference configurations

- **meta-poky**
  - Poky reference distribution layer

- **meta-yocto-bsp**
  - Provides reference Board Support Packages (BSPs)

---

### Custom Layers

#### meta-custom
- Custom Yocto layer for project-specific software and images
- Used to add **custom C libraries and applications**, including:
  - `dynallocator`
  - `mydynamic`
  - `mystatic`
- Contains custom recipes under:
  - `meta-custom/recipes-*`
- Defines **custom Linux images** that include these components
- Enables seamless integration of proprietary or application-specific software into the final image

#### meta-skeleton
- Example/template layer
- Useful as a reference for creating new custom layers and recipes

---

## Configuration Files

- **build/conf/**
  - `bblayers.conf`  
    - Defines which Yocto layers are included in the build
  - `local.conf`  
    - Specifies machine configuration, image features, compiler options, and build settings

These files control how images are built and which components are included.

---

## Custom Image and Recipe Support

- Custom recipes located under:
  - `meta-custom/recipes-*`
- Supports:
  - Custom user-space applications
  - Static and dynamic libraries
  - Image-level customization
- Enables fine-grained control over:
  - Installed packages
  - Runtime services
  - Filesystem layout

---

## Summary

This workspace is designed to:

- Build **custom Linux images** for Raspberry Pi 5
- Integrate **custom C libraries and applications**
- Provide a scalable **Yocto-based embedded Linux workflow**
- Allow full control over OS, packages, and system configuration

The setup is suitable for **embedded Linux engineers**, **BSP development**, and **production-grade custom Linux systems**.

---
