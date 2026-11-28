// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "RdlaboCapacitorScreenshotEvent",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "RdlaboCapacitorScreenshotEvent",
            targets: ["ScreenshotEventPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0-rc.1")
    ],
    targets: [
        .target(
            name: "ScreenshotEventPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/ScreenshotEventPlugin"),
        .testTarget(
            name: "ScreenshotEventPluginTests",
            dependencies: ["ScreenshotEventPlugin"],
            path: "ios/Tests/ScreenshotEventPluginTests")
    ]
)